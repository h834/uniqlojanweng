package androidx.media3.datasource;

import a0.f;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import d2.y;
import e2.d;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* loaded from: classes.dex */
public final class RawResourceDataSource extends e2.a {

    /* renamed from: e, reason: collision with root package name */
    public final Resources f4345e;

    /* renamed from: f, reason: collision with root package name */
    public final String f4346f;

    /* renamed from: g, reason: collision with root package name */
    public Uri f4347g;
    public AssetFileDescriptor h;

    /* renamed from: i, reason: collision with root package name */
    public FileInputStream f4348i;

    /* renamed from: j, reason: collision with root package name */
    public long f4349j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f4350k;

    /* loaded from: classes.dex */
    public static class RawResourceDataSourceException extends DataSourceException {
        public RawResourceDataSourceException(int i10, String str, Exception exc) {
            super(i10, str, exc);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f4345e = context.getResources();
        this.f4346f = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i10) {
        return Uri.parse("rawresource:///" + i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x003f, code lost:
    
        if (r3.matches("\\d+") != false) goto L84;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0149  */
    @Override // androidx.media3.datasource.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(d dVar) {
        int parseInt;
        AssetFileDescriptor openRawResourceFd;
        long min;
        String h;
        Uri uri = dVar.f12412a;
        this.f4347g = uri;
        boolean equals = TextUtils.equals("rawresource", uri.getScheme());
        Resources resources = this.f4345e;
        try {
            try {
                if (!equals) {
                    if (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1) {
                        String lastPathSegment = uri.getLastPathSegment();
                        lastPathSegment.getClass();
                    }
                    if (TextUtils.equals("android.resource", uri.getScheme())) {
                        String path = uri.getPath();
                        path.getClass();
                        if (path.startsWith("/")) {
                            path = path.substring(1);
                        }
                        String host = uri.getHost();
                        StringBuilder sb2 = new StringBuilder();
                        if (TextUtils.isEmpty(host)) {
                            h = "";
                        } else {
                            h = f.h(host, ":");
                        }
                        parseInt = resources.getIdentifier(a0.a.n(sb2, h, path), "raw", this.f4346f);
                        if (parseInt == 0) {
                            throw new RawResourceDataSourceException(2005, "Resource not found.", null);
                        }
                        p(dVar);
                        openRawResourceFd = resources.openRawResourceFd(parseInt);
                        this.h = openRawResourceFd;
                        if (openRawResourceFd == null) {
                            long length = openRawResourceFd.getLength();
                            FileInputStream fileInputStream = new FileInputStream(openRawResourceFd.getFileDescriptor());
                            this.f4348i = fileInputStream;
                            long j10 = dVar.f12417f;
                            try {
                                if (length != -1 && j10 > length) {
                                    throw new RawResourceDataSourceException(2008, null, null);
                                }
                                long startOffset = openRawResourceFd.getStartOffset();
                                long skip = fileInputStream.skip(startOffset + j10) - startOffset;
                                if (skip == j10) {
                                    if (length == -1) {
                                        FileChannel channel = fileInputStream.getChannel();
                                        if (channel.size() == 0) {
                                            this.f4349j = -1L;
                                        } else {
                                            long size = channel.size() - channel.position();
                                            this.f4349j = size;
                                            if (size < 0) {
                                                throw new RawResourceDataSourceException(2008, null, null);
                                            }
                                        }
                                    } else {
                                        long j11 = length - skip;
                                        this.f4349j = j11;
                                        if (j11 < 0) {
                                            throw new DataSourceException(2008);
                                        }
                                    }
                                    long j12 = dVar.f12418g;
                                    if (j12 != -1) {
                                        long j13 = this.f4349j;
                                        if (j13 == -1) {
                                            min = j12;
                                        } else {
                                            min = Math.min(j13, j12);
                                        }
                                        this.f4349j = min;
                                    }
                                    this.f4350k = true;
                                    q(dVar);
                                    if (j12 == -1) {
                                        return this.f4349j;
                                    }
                                    return j12;
                                }
                                throw new RawResourceDataSourceException(2008, null, null);
                            } catch (RawResourceDataSourceException e10) {
                                throw e10;
                            } catch (IOException e11) {
                                throw new RawResourceDataSourceException(2000, null, e11);
                            }
                        }
                        throw new RawResourceDataSourceException(2000, androidx.activity.b.d("Resource is compressed: ", uri), null);
                    }
                    throw new RawResourceDataSourceException(1004, "URI must either use scheme rawresource or android.resource", null);
                }
                openRawResourceFd = resources.openRawResourceFd(parseInt);
                this.h = openRawResourceFd;
                if (openRawResourceFd == null) {
                }
            } catch (Resources.NotFoundException e12) {
                throw new RawResourceDataSourceException(2005, null, e12);
            }
            String lastPathSegment2 = uri.getLastPathSegment();
            lastPathSegment2.getClass();
            parseInt = Integer.parseInt(lastPathSegment2);
            p(dVar);
        } catch (NumberFormatException unused) {
            throw new RawResourceDataSourceException(1004, "Resource identifier must be an integer.", null);
        }
    }

    @Override // androidx.media3.datasource.a
    public final void close() {
        this.f4347g = null;
        try {
            try {
                FileInputStream fileInputStream = this.f4348i;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f4348i = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.h;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e10) {
                        throw new RawResourceDataSourceException(2000, null, e10);
                    }
                } finally {
                    this.h = null;
                    if (this.f4350k) {
                        this.f4350k = false;
                        o();
                    }
                }
            } catch (IOException e11) {
                throw new RawResourceDataSourceException(2000, null, e11);
            }
        } catch (Throwable th2) {
            this.f4348i = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.h;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.h = null;
                    if (this.f4350k) {
                        this.f4350k = false;
                        o();
                    }
                    throw th2;
                } catch (IOException e12) {
                    throw new RawResourceDataSourceException(2000, null, e12);
                }
            } finally {
                this.h = null;
                if (this.f4350k) {
                    this.f4350k = false;
                    o();
                }
            }
        }
    }

    @Override // androidx.media3.datasource.a
    public final Uri getUri() {
        return this.f4347g;
    }

    @Override // a2.h
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f4349j;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new RawResourceDataSourceException(2000, null, e10);
            }
        }
        FileInputStream fileInputStream = this.f4348i;
        int i12 = y.f11361a;
        int read = fileInputStream.read(bArr, i10, i11);
        if (read == -1) {
            if (this.f4349j == -1) {
                return -1;
            }
            throw new RawResourceDataSourceException(2000, "End of stream reached having not read sufficient data.", new EOFException());
        }
        long j11 = this.f4349j;
        if (j11 != -1) {
            this.f4349j = j11 - read;
        }
        n(read);
        return read;
    }
}
