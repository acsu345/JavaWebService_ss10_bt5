package com.rikkeistore.config.logging;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.encoder.EncoderBase;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Map;

public class JsonLogEncoder extends EncoderBase<ILoggingEvent> {

    @Override
    public byte[] headerBytes() {
        return new byte[0];
    }

    @Override
    public byte[] encode(ILoggingEvent event) {
        Map<String, String> mdc = event.getMDCPropertyMap();
        String requestId = mdc == null ? "" : mdc.getOrDefault("requestId", "");

        StringBuilder json = new StringBuilder();
        json.append('{');
        appendField(json, "timestamp", Instant.ofEpochMilli(event.getTimeStamp()).toString());
        json.append(',');
        appendField(json, "level", event.getLevel().toString());
        json.append(',');
        appendField(json, "requestId", requestId);
        json.append(',');
        appendField(json, "thread", event.getThreadName());
        json.append(',');
        appendField(json, "logger", event.getLoggerName());
        json.append(',');
        appendField(json, "message", event.getFormattedMessage());

        if (event.getThrowableProxy() != null) {
            json.append(',');
            appendField(
                    json,
                    "exception",
                    event.getThrowableProxy().getClassName() + ": " + event.getThrowableProxy().getMessage()
            );
        }

        json.append('}');
        json.append(System.lineSeparator());
        return json.toString().getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public byte[] footerBytes() {
        return new byte[0];
    }

    private void appendField(StringBuilder json, String key, String value) {
        json.append('"')
                .append(escape(key))
                .append("\":\"")
                .append(escape(value))
                .append('"');
    }

    private String escape(String value) {
        if (value == null) {
            return "";
        }

        StringBuilder escaped = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char current = value.charAt(i);
            switch (current) {
                case '"':
                    escaped.append("\\\"");
                    break;
                case '\\':
                    escaped.append("\\\\");
                    break;
                case '\b':
                    escaped.append("\\b");
                    break;
                case '\f':
                    escaped.append("\\f");
                    break;
                case '\n':
                    escaped.append("\\n");
                    break;
                case '\r':
                    escaped.append("\\r");
                    break;
                case '\t':
                    escaped.append("\\t");
                    break;
                default:
                    if (current < 0x20) {
                        escaped.append(String.format("\\u%04x", (int) current));
                    } else {
                        escaped.append(current);
                    }
                    break;
            }
        }

        return escaped.toString();
    }
}
