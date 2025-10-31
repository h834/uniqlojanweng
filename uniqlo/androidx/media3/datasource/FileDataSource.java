package androidx.media3.datasource;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import d2.y;
import e2.d;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes.dex */
public final class FileDataSource extends e2.a {

    /* renamed from: e, reason: collision with root package name */
    public RandomAccessFile f4337e;

    /* renamed from: f, reason: collision with root package name */
    public Uri f4338f;

    /* renamed from: g, reason: collision with root package name */
    public long f4339g;
    public boolean h;

    /* loaded from: classes.dex */
    public static class FileDataSourceException extends DataSourceException {
        public FileDataSourceException(int i10, Exception exc) {
            super(i10, exc);
        }

        public FileDataSourceException(int i10, String str, FileNotFoundException fileNotFoundException) {
            super(i10, str, fileNotFoundException);
        }
    }

    /* loaded from: classes.dex */
    public static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static boolean b(Throwable th2) {
            if ((th2 instanceof ErrnoException) && ((ErrnoException) th2).errno == OsConstants.EACCES) {
                return true;
            }
            return false;
        }
    }

    public FileDataSource() {
        super(false);
    }

    @Override // androidx.media3.datasource.a
    public final long a(d dVar) {
        Uri uri = dVar.f12412a;
        long j10 = dVar.f12417f;
        this.f4338f = uri;
        p(dVar);
        int i10 = 2006;
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.f4337e = randomAccessFile;
            try {
                randomAccessFile.seek(j10);
                long j11 = dVar.f12418g;
                if (j11 == -1) {
                    j11 = this.f4337e.length() - j10;
                }
                this.f4339g = j11;
                if (j11 >= 0) {
                    this.h = true;
                    q(dVar);
                    return this.f4339g;
                }
                throw new FileDataSourceException(2008, null, null);
            } catch (IOException e10) {
                throw new FileDataSourceException(2000, e10);
            }
        } catch (FileNotFoundException e11) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                if (y.f11361a < 21 || !a.b(e11.getCause())) {
                    i10 = 2005;
                }
                throw new FileDataSourceException(i10, e11);
            }
            throw new FileDataSourceException(1004, String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e11);
        } catch (SecurityException e12) {
            throw new FileDataSourceException(2006, e12);
        } catch (RuntimeException e13) {
            throw new FileDataSourceException(2000, e13);
        }
    }

    @Override // androidx.media3.datasource.a
    public final void close() {
        this.f4338f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f4337e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e10) {
                throw new FileDataSourceException(2000, e10);
            }
        } finally {
            this.f4337e = null;
            if (this.h) {
                this.h = false;
                o();
            }
        }
    }

    @Override // androidx.media3.datasource.a
    public final Uri getUri() {
        return this.f4338f;
    }

    @Override // a2.h
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f4339g;
        if (j10 == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f4337e;
            int i12 = y.f11361a;
            int read = randomAccessFile.read(bArr, i10, (int) Math.min(j10, i11));
            if (read > 0) {
                this.f4339g -= read;
                n(read);
            }
            return read;
        } catch (IOException e10) {
            throw new FileDataSourceException(2000, e10);
        }
    }
}
