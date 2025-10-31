package androidx.media3.datasource;

import ag.x;
import e2.d;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface HttpDataSource extends androidx.media3.datasource.a {

    /* loaded from: classes.dex */
    public static final class CleartextNotPermittedException extends HttpDataSourceException {
        public CleartextNotPermittedException(IOException iOException) {
            super("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", iOException, 2007);
        }
    }

    /* loaded from: classes.dex */
    public static final class InvalidContentTypeException extends HttpDataSourceException {
        public InvalidContentTypeException(String str) {
            super(a0.a.k("Invalid content type: ", str), 2003);
        }
    }

    /* loaded from: classes.dex */
    public static final class InvalidResponseCodeException extends HttpDataSourceException {

        /* renamed from: d, reason: collision with root package name */
        public final int f4341d;

        /* renamed from: e, reason: collision with root package name */
        public final Map<String, List<String>> f4342e;

        public InvalidResponseCodeException(int i10, DataSourceException dataSourceException, Map map) {
            super(x.f("Response code: ", i10), dataSourceException, 2004);
            this.f4341d = i10;
            this.f4342e = map;
        }
    }

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final HashMap f4343a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        public Map<String, String> f4344b;

        public final synchronized Map<String, String> a() {
            if (this.f4344b == null) {
                this.f4344b = Collections.unmodifiableMap(new HashMap(this.f4343a));
            }
            return this.f4344b;
        }
    }

    @Override // androidx.media3.datasource.a
    long a(d dVar);

    @Override // androidx.media3.datasource.a
    Map<String, List<String>> b();

    @Override // androidx.media3.datasource.a
    void close();

    @Override // a2.h
    int read(byte[] bArr, int i10, int i11);

    /* loaded from: classes.dex */
    public static class HttpDataSourceException extends DataSourceException {

        /* renamed from: c, reason: collision with root package name */
        public final int f4340c;

        public HttpDataSourceException(int i10) {
            super(i10 == 2000 ? 2001 : i10);
            this.f4340c = 1;
        }

        public static HttpDataSourceException a(IOException iOException, int i10) {
            int i11;
            String message = iOException.getMessage();
            if (iOException instanceof SocketTimeoutException) {
                i11 = 2002;
            } else if (iOException instanceof InterruptedIOException) {
                i11 = 1004;
            } else if (message != null && fe.b.p(message).matches("cleartext.*not permitted.*")) {
                i11 = 2007;
            } else {
                i11 = 2001;
            }
            if (i11 == 2007) {
                return new CleartextNotPermittedException(iOException);
            }
            return new HttpDataSourceException(iOException, i11, i10);
        }

        public HttpDataSourceException(String str, int i10) {
            super(str, i10 == 2000 ? 2001 : i10);
            this.f4340c = 1;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public HttpDataSourceException(IOException iOException, int i10, int i11) {
            super(i10, iOException);
            if (i10 == 2000 && i11 == 1) {
                i10 = 2001;
            }
            this.f4340c = i11;
        }

        public HttpDataSourceException(String str, IOException iOException, int i10) {
            super(i10 == 2000 ? 2001 : i10, str, iOException);
            this.f4340c = 1;
        }
    }
}
