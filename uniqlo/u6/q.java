package u6;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* compiled from: ImageReader.java */
/* loaded from: classes.dex */
public interface q {

    /* compiled from: ImageReader.java */
    /* loaded from: classes.dex */
    public static final class a implements q {

        /* renamed from: a, reason: collision with root package name */
        public final l6.k f32204a;

        /* renamed from: b, reason: collision with root package name */
        public final o6.b f32205b;

        /* renamed from: c, reason: collision with root package name */
        public final List<ImageHeaderParser> f32206c;

        public a(o6.b bVar, InputStream inputStream, List list) {
            h7.j.b(bVar);
            this.f32205b = bVar;
            h7.j.b(list);
            this.f32206c = list;
            this.f32204a = new l6.k(inputStream, bVar);
        }

        @Override // u6.q
        public final int a() {
            t tVar = this.f32204a.f22215a;
            tVar.reset();
            return com.bumptech.glide.load.a.a(this.f32205b, tVar, this.f32206c);
        }

        @Override // u6.q
        public final Bitmap b(BitmapFactory.Options options) {
            t tVar = this.f32204a.f22215a;
            tVar.reset();
            return BitmapFactory.decodeStream(tVar, null, options);
        }

        @Override // u6.q
        public final void c() {
            t tVar = this.f32204a.f22215a;
            synchronized (tVar) {
                tVar.f32215c = tVar.f32213a.length;
            }
        }

        @Override // u6.q
        public final ImageHeaderParser.ImageType d() {
            t tVar = this.f32204a.f22215a;
            tVar.reset();
            return com.bumptech.glide.load.a.b(this.f32205b, tVar, this.f32206c);
        }
    }

    int a();

    Bitmap b(BitmapFactory.Options options);

    void c();

    ImageHeaderParser.ImageType d();

    /* compiled from: ImageReader.java */
    /* loaded from: classes.dex */
    public static final class b implements q {

        /* renamed from: a, reason: collision with root package name */
        public final o6.b f32207a;

        /* renamed from: b, reason: collision with root package name */
        public final List<ImageHeaderParser> f32208b;

        /* renamed from: c, reason: collision with root package name */
        public final l6.m f32209c;

        public b(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, o6.b bVar) {
            h7.j.b(bVar);
            this.f32207a = bVar;
            h7.j.b(list);
            this.f32208b = list;
            this.f32209c = new l6.m(parcelFileDescriptor);
        }

        @Override // u6.q
        public final int a() {
            t tVar;
            l6.m mVar = this.f32209c;
            o6.b bVar = this.f32207a;
            List<ImageHeaderParser> list = this.f32208b;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ImageHeaderParser imageHeaderParser = list.get(i10);
                try {
                    tVar = new t(new FileInputStream(mVar.a().getFileDescriptor()), bVar);
                    try {
                        int b9 = imageHeaderParser.b(tVar, bVar);
                        try {
                            tVar.close();
                        } catch (IOException unused) {
                        }
                        mVar.a();
                        if (b9 != -1) {
                            return b9;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (tVar != null) {
                            try {
                                tVar.close();
                            } catch (IOException unused2) {
                            }
                        }
                        mVar.a();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    tVar = null;
                }
            }
            return -1;
        }

        @Override // u6.q
        public final Bitmap b(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.f32209c.a().getFileDescriptor(), null, options);
        }

        @Override // u6.q
        public final ImageHeaderParser.ImageType d() {
            t tVar;
            l6.m mVar = this.f32209c;
            o6.b bVar = this.f32207a;
            List<ImageHeaderParser> list = this.f32208b;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ImageHeaderParser imageHeaderParser = list.get(i10);
                try {
                    tVar = new t(new FileInputStream(mVar.a().getFileDescriptor()), bVar);
                    try {
                        ImageHeaderParser.ImageType c10 = imageHeaderParser.c(tVar);
                        try {
                            tVar.close();
                        } catch (IOException unused) {
                        }
                        mVar.a();
                        if (c10 != ImageHeaderParser.ImageType.UNKNOWN) {
                            return c10;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (tVar != null) {
                            try {
                                tVar.close();
                            } catch (IOException unused2) {
                            }
                        }
                        mVar.a();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    tVar = null;
                }
            }
            return ImageHeaderParser.ImageType.UNKNOWN;
        }

        @Override // u6.q
        public final void c() {
        }
    }
}
