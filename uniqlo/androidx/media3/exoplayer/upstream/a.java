package androidx.media3.exoplayer.upstream;

import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.b;
import com.facebook.stetho.websocket.CloseCodes;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: DefaultLoadErrorHandlingPolicy.java */
/* loaded from: classes.dex */
public class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public final int f5221a;

    public a() {
        this(-1);
    }

    @Override // androidx.media3.exoplayer.upstream.b
    public long a(b.c cVar) {
        boolean z10;
        Throwable th2 = cVar.f5228a;
        if (!(th2 instanceof ParserException) && !(th2 instanceof FileNotFoundException) && !(th2 instanceof HttpDataSource.CleartextNotPermittedException) && !(th2 instanceof Loader.UnexpectedLoaderException)) {
            int i10 = DataSourceException.f4335b;
            while (true) {
                if (th2 != null) {
                    if ((th2 instanceof DataSourceException) && ((DataSourceException) th2).f4336a == 2008) {
                        z10 = true;
                        break;
                    }
                    th2 = th2.getCause();
                } else {
                    z10 = false;
                    break;
                }
            }
            if (!z10) {
                return Math.min((cVar.f5229b - 1) * CloseCodes.NORMAL_CLOSURE, 5000);
            }
        }
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.upstream.b
    public final int b(int i10) {
        int i11 = this.f5221a;
        if (i11 == -1) {
            if (i10 == 7) {
                return 6;
            }
            return 3;
        }
        return i11;
    }

    @Override // androidx.media3.exoplayer.upstream.b
    public final b.C0052b c(b.a aVar, b.c cVar) {
        boolean z10;
        int i10;
        IOException iOException = cVar.f5228a;
        if (!(iOException instanceof HttpDataSource.InvalidResponseCodeException) || ((i10 = ((HttpDataSource.InvalidResponseCodeException) iOException).f4341d) != 403 && i10 != 404 && i10 != 410 && i10 != 416 && i10 != 500 && i10 != 503)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            return null;
        }
        if (aVar.a(1)) {
            return new b.C0052b(1, 300000L);
        }
        if (!aVar.a(2)) {
            return null;
        }
        return new b.C0052b(2, 60000L);
    }

    public a(int i10) {
        this.f5221a = i10;
    }
}
