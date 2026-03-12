package com.knowledge.back.filter;

import javax.servlet.ServletOutputStream;
import javax.servlet.WriteListener;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletResponseWrapper;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;

public class ContentCachingResponseWrapper extends HttpServletResponseWrapper {

    private final ByteArrayOutputStream cache = new ByteArrayOutputStream();
    private final ServletOutputStream outputStream = new CacheServletOutputStream(cache);
    private PrintWriter writer;

    public ContentCachingResponseWrapper(HttpServletResponse response) {
        super(response);
    }

    @Override
    public ServletOutputStream getOutputStream() throws IOException {
        return outputStream;
    }

    @Override
    public PrintWriter getWriter() throws IOException {
        if (writer == null) {
            try {
                writer = new PrintWriter(new ServletOutputStreamWriter(cache, "UTF-8"));
            } catch (java.io.UnsupportedEncodingException e) {
                throw new IOException("Unsupported encoding", e);
            }
        }
        return writer;
    }

    @Override
    public void flushBuffer() throws IOException {
        if (writer != null) {
            writer.flush();
        }
        super.flushBuffer();
    }

    public void writeToOriginalResponse() throws IOException {
        if (!isCommitted()) {
            byte[] content = cache.toByteArray();
            if (content.length > 0) {
                getResponse().setContentLength(content.length);
                getResponse().getOutputStream().write(content);
            }
        }
    }

    public String getContent() {
        try {
            if (writer != null) {
                writer.flush();
            }
            return cache.toString("UTF-8");
        } catch (Exception e) {
            return "";
        }
    }

    private static class CacheServletOutputStream extends ServletOutputStream {
        private final ByteArrayOutputStream cache;

        public CacheServletOutputStream(ByteArrayOutputStream cache) {
            this.cache = cache;
        }

        @Override
        public void write(int b) throws IOException {
            cache.write(b);
        }

        @Override
        public boolean isReady() {
            return true;
        }

        @Override
        public void setWriteListener(WriteListener listener) {
        }
    }

    private static class ServletOutputStreamWriter extends java.io.OutputStreamWriter {
        public ServletOutputStreamWriter(ByteArrayOutputStream out, String charset)
                throws java.io.UnsupportedEncodingException {
            super(out, charset);
        }
    }
}
