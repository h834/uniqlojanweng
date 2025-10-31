package e2;

import android.net.Uri;
import android.util.Base64;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import d2.y;
import java.net.URLDecoder;

/* compiled from: DataSchemeDataSource.java */
/* loaded from: classes.dex */
public final class b extends a {

    /* renamed from: e, reason: collision with root package name */
    public d f12403e;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f12404f;

    /* renamed from: g, reason: collision with root package name */
    public int f12405g;
    public int h;

    public b() {
        super(false);
    }

    @Override // androidx.media3.datasource.a
    public final long a(d dVar) {
        p(dVar);
        this.f12403e = dVar;
        Uri uri = dVar.f12412a;
        String scheme = uri.getScheme();
        ac.g.b("Unsupported scheme: " + scheme, "data".equals(scheme));
        String schemeSpecificPart = uri.getSchemeSpecificPart();
        int i10 = y.f11361a;
        String[] split = schemeSpecificPart.split(",", -1);
        if (split.length == 2) {
            String str = split[1];
            if (split[0].contains(";base64")) {
                try {
                    this.f12404f = Base64.decode(str, 0);
                } catch (IllegalArgumentException e10) {
                    throw new ParserException(a0.a.k("Error while parsing Base64 encoded string: ", str), e10, true, 0);
                }
            } else {
                this.f12404f = y.C(URLDecoder.decode(str, wd.d.f34168a.name()));
            }
            byte[] bArr = this.f12404f;
            long length = bArr.length;
            long j10 = dVar.f12417f;
            if (j10 <= length) {
                int i11 = (int) j10;
                this.f12405g = i11;
                int length2 = bArr.length - i11;
                this.h = length2;
                long j11 = dVar.f12418g;
                if (j11 != -1) {
                    this.h = (int) Math.min(length2, j11);
                }
                q(dVar);
                if (j11 == -1) {
                    return this.h;
                }
                return j11;
            }
            this.f12404f = null;
            throw new DataSourceException(2008);
        }
        throw new ParserException(androidx.activity.b.d("Unexpected URI format: ", uri), null, true, 0);
    }

    @Override // androidx.media3.datasource.a
    public final void close() {
        if (this.f12404f != null) {
            this.f12404f = null;
            o();
        }
        this.f12403e = null;
    }

    @Override // androidx.media3.datasource.a
    public final Uri getUri() {
        d dVar = this.f12403e;
        if (dVar != null) {
            return dVar.f12412a;
        }
        return null;
    }

    @Override // a2.h
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.h;
        if (i12 == 0) {
            return -1;
        }
        int min = Math.min(i11, i12);
        byte[] bArr2 = this.f12404f;
        int i13 = y.f11361a;
        System.arraycopy(bArr2, this.f12405g, bArr, i10, min);
        this.f12405g += min;
        this.h -= min;
        n(min);
        return min;
    }
}
