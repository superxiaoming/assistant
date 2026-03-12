package com.knowledge.back.filter;

import javax.servlet.*;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;

public class ResponseWrapper extends javax.servlet.http.HttpServletResponseWrapper {

    private StringWriter writer;
    private ServletOutputStream outputStream;

    public ResponseWrapper(HttpServletResponse response) {
        super(response);
    }

    @Override
    public ServletOutputStream getOutputStream() throws IOException {
        if (outputStream == null) {
            outputStream = new ServletOutputStream() {
                private boolean closed = false;

                @Override
                public void write(int b) throws IOException {
                    if (writer == null) {
                        writer = new StringWriter();
                    }
                    writer.write(b);
                }

                @Override
                public boolean isReady() {
                    return true;
                }

                @Override
                public void setWriteListener(WriteListener listener) {
                }

                @Override
                public void close() throws IOException {
                    super.close();
                    closed = true;
                }
            };
        }
        return outputStream;
    }

    @Override
    public PrintWriter getWriter() throws IOException {
        if (writer == null) {
            writer = new StringWriter();
        }
        return new PrintWriter(writer);
    }

    public String getResponseContent() {
        if (writer != null) {
            return writer.toString();
        }
        return "";
    }
}
