package androidx.media3.datasource;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import d2.y;
import e2.d;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class AssetDataSource extends e2.a {

    /* renamed from: e, reason: collision with root package name */
    public final AssetManager f4326e;

    /* renamed from: f, reason: collision with root package name */
    public Uri f4327f;

    /* renamed from: g, reason: collision with root package name */
    public InputStream f4328g;
    public long h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f4329i;

    /* loaded from: classes.dex */
    public static final class AssetDataSourceException extends DataSourceException {
        public AssetDataSourceException(int i10, IOException iOException) {
            super(i10, iOException);
        }
    }

    public AssetDataSource(Context context) {
        super(false);
        this.f4326e = context.getAssets();
    }

    @Override // androidx.media3.datasource.a
    public final long a(d dVar) {
        int i10;
        try {
            Uri uri = dVar.f12412a;
            long j10 = dVar.f12417f;
            this.f4327f = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            p(dVar);
            InputStream open = this.f4326e.open(path, 1);
            this.f4328g = open;
            if (open.skip(j10) >= j10) {
                long j11 = dVar.f12418g;
                if (j11 != -1) {
                    this.h = j11;
                } else {
                    long available = this.f4328g.available();
                    this.h = available;
                    if (available == 2147483647L) {
                        this.h = -1L;
                    }
                }
                this.f4329i = true;
                q(dVar);
                return this.h;
            }
            throw new AssetDataSourceException(2008, null);
        } catch (AssetDataSourceException e10) {
            throw e10;
        } catch (IOException e11) {
            if (e11 instanceof FileNotFoundException) {
                i10 = 2005;
            } else {
                i10 = 2000;
            }
            throw new AssetDataSourceException(i10, e11);
        }
    }

    @Override // androidx.media3.datasource.a
    public final void close() {
        this.f4327f = null;
        try {
            try {
                InputStream inputStream = this.f4328g;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e10) {
                throw new AssetDataSourceException(2000, e10);
            }
        } finally {
            this.f4328g = null;
            if (this.f4329i) {
                this.f4329i = false;
                o();
            }
        }
    }

    @Override // androidx.media3.datasource.a
    public final Uri getUri() {
        return this.f4327f;
    }

    @Override // a2.h
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.h;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new AssetDataSourceException(2000, e10);
            }
        }
        InputStream inputStream = this.f4328g;
        int i12 = y.f11361a;
        int read = inputStream.read(bArr, i10, i11);
        if (read == -1) {
            return -1;
        }
        long j11 = this.h;
        if (j11 != -1) {
            this.h = j11 - read;
        }
        n(read);
        return read;
    }
}
