package androidx.media3.datasource;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import d2.y;
import e2.d;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* loaded from: classes.dex */
public final class ContentDataSource extends e2.a {

    /* renamed from: e, reason: collision with root package name */
    public final ContentResolver f4330e;

    /* renamed from: f, reason: collision with root package name */
    public Uri f4331f;

    /* renamed from: g, reason: collision with root package name */
    public AssetFileDescriptor f4332g;
    public FileInputStream h;

    /* renamed from: i, reason: collision with root package name */
    public long f4333i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f4334j;

    /* loaded from: classes.dex */
    public static class ContentDataSourceException extends DataSourceException {
        public ContentDataSourceException(IOException iOException, int i10) {
            super(i10, iOException);
        }
    }

    public ContentDataSource(Context context) {
        super(false);
        this.f4330e = context.getContentResolver();
    }

    @Override // androidx.media3.datasource.a
    public final long a(d dVar) {
        AssetFileDescriptor openAssetFileDescriptor;
        long min;
        int i10 = 2000;
        try {
            Uri uri = dVar.f12412a;
            this.f4331f = uri;
            p(dVar);
            boolean equals = "content".equals(dVar.f12412a.getScheme());
            ContentResolver contentResolver = this.f4330e;
            if (equals) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                openAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(uri, "*/*", bundle);
            } else {
                openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
            }
            this.f4332g = openAssetFileDescriptor;
            if (openAssetFileDescriptor != null) {
                long length = openAssetFileDescriptor.getLength();
                FileInputStream fileInputStream = new FileInputStream(openAssetFileDescriptor.getFileDescriptor());
                this.h = fileInputStream;
                long j10 = dVar.f12417f;
                if (length != -1 && j10 > length) {
                    throw new ContentDataSourceException(null, 2008);
                }
                long startOffset = openAssetFileDescriptor.getStartOffset();
                long skip = fileInputStream.skip(startOffset + j10) - startOffset;
                if (skip == j10) {
                    if (length == -1) {
                        FileChannel channel = fileInputStream.getChannel();
                        long size = channel.size();
                        if (size == 0) {
                            this.f4333i = -1L;
                        } else {
                            long position = size - channel.position();
                            this.f4333i = position;
                            if (position < 0) {
                                throw new ContentDataSourceException(null, 2008);
                            }
                        }
                    } else {
                        long j11 = length - skip;
                        this.f4333i = j11;
                        if (j11 < 0) {
                            throw new ContentDataSourceException(null, 2008);
                        }
                    }
                    long j12 = dVar.f12418g;
                    if (j12 != -1) {
                        long j13 = this.f4333i;
                        if (j13 == -1) {
                            min = j12;
                        } else {
                            min = Math.min(j13, j12);
                        }
                        this.f4333i = min;
                    }
                    this.f4334j = true;
                    q(dVar);
                    if (j12 == -1) {
                        return this.f4333i;
                    }
                    return j12;
                }
                throw new ContentDataSourceException(null, 2008);
            }
            throw new ContentDataSourceException(new IOException("Could not open file descriptor for: " + uri), 2000);
        } catch (ContentDataSourceException e10) {
            throw e10;
        } catch (IOException e11) {
            if (e11 instanceof FileNotFoundException) {
                i10 = 2005;
            }
            throw new ContentDataSourceException(e11, i10);
        }
    }

    @Override // androidx.media3.datasource.a
    public final void close() {
        this.f4331f = null;
        try {
            try {
                FileInputStream fileInputStream = this.h;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f4332g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } finally {
                        this.f4332g = null;
                        if (this.f4334j) {
                            this.f4334j = false;
                            o();
                        }
                    }
                } catch (IOException e10) {
                    throw new ContentDataSourceException(e10, 2000);
                }
            } catch (IOException e11) {
                throw new ContentDataSourceException(e11, 2000);
            }
        } catch (Throwable th2) {
            this.h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f4332g;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f4332g = null;
                    if (this.f4334j) {
                        this.f4334j = false;
                        o();
                    }
                    throw th2;
                } catch (IOException e12) {
                    throw new ContentDataSourceException(e12, 2000);
                }
            } finally {
                this.f4332g = null;
                if (this.f4334j) {
                    this.f4334j = false;
                    o();
                }
            }
        }
    }

    @Override // androidx.media3.datasource.a
    public final Uri getUri() {
        return this.f4331f;
    }

    @Override // a2.h
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f4333i;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new ContentDataSourceException(e10, 2000);
            }
        }
        FileInputStream fileInputStream = this.h;
        int i12 = y.f11361a;
        int read = fileInputStream.read(bArr, i10, i11);
        if (read == -1) {
            return -1;
        }
        long j11 = this.f4333i;
        if (j11 != -1) {
            this.f4333i = j11 - read;
        }
        n(read);
        return read;
    }
}
