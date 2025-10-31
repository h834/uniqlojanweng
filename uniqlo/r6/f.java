package r6;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import l6.d;
import r6.o;

/* compiled from: FileLoader.java */
/* loaded from: classes.dex */
public final class f<Data> implements o<File, Data> {

    /* renamed from: a, reason: collision with root package name */
    public final d<Data> f29051a;

    /* compiled from: FileLoader.java */
    /* loaded from: classes.dex */
    public static class a<Data> implements p<File, Data> {

        /* renamed from: a, reason: collision with root package name */
        public final d<Data> f29052a;

        public a(d<Data> dVar) {
            this.f29052a = dVar;
        }

        @Override // r6.p
        @NonNull
        public final o<File, Data> b(@NonNull s sVar) {
            return new f(this.f29052a);
        }
    }

    /* compiled from: FileLoader.java */
    /* loaded from: classes.dex */
    public static class b extends a<ParcelFileDescriptor> {

        /* compiled from: FileLoader.java */
        /* loaded from: classes.dex */
        public class a implements d<ParcelFileDescriptor> {
            @Override // r6.f.d
            public final Class<ParcelFileDescriptor> a() {
                return ParcelFileDescriptor.class;
            }

            @Override // r6.f.d
            public final void b(ParcelFileDescriptor parcelFileDescriptor) {
                parcelFileDescriptor.close();
            }

            @Override // r6.f.d
            public final ParcelFileDescriptor c(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public b() {
            super(new a());
        }
    }

    /* compiled from: FileLoader.java */
    /* loaded from: classes.dex */
    public interface d<Data> {
        Class<Data> a();

        void b(Data data);

        Data c(File file);
    }

    /* compiled from: FileLoader.java */
    /* loaded from: classes.dex */
    public static class e extends a<InputStream> {

        /* compiled from: FileLoader.java */
        /* loaded from: classes.dex */
        public class a implements d<InputStream> {
            @Override // r6.f.d
            public final Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // r6.f.d
            public final void b(InputStream inputStream) {
                inputStream.close();
            }

            @Override // r6.f.d
            public final InputStream c(File file) {
                return new FileInputStream(file);
            }
        }

        public e() {
            super(new a());
        }
    }

    public f(d<Data> dVar) {
        this.f29051a = dVar;
    }

    @Override // r6.o
    public final o.a a(@NonNull File file, int i10, int i11, @NonNull k6.g gVar) {
        File file2 = file;
        return new o.a(new g7.d(file2), new c(file2, this.f29051a));
    }

    @Override // r6.o
    public final /* bridge */ /* synthetic */ boolean b(@NonNull File file) {
        return true;
    }

    /* compiled from: FileLoader.java */
    /* loaded from: classes.dex */
    public static final class c<Data> implements l6.d<Data> {

        /* renamed from: a, reason: collision with root package name */
        public final File f29053a;

        /* renamed from: b, reason: collision with root package name */
        public final d<Data> f29054b;

        /* renamed from: c, reason: collision with root package name */
        public Data f29055c;

        public c(File file, d<Data> dVar) {
            this.f29053a = file;
            this.f29054b = dVar;
        }

        @Override // l6.d
        @NonNull
        public final Class<Data> a() {
            return this.f29054b.a();
        }

        @Override // l6.d
        public final void b() {
            Data data = this.f29055c;
            if (data != null) {
                try {
                    this.f29054b.b(data);
                } catch (IOException unused) {
                }
            }
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, Data] */
        @Override // l6.d
        public final void c(@NonNull com.bumptech.glide.h hVar, @NonNull d.a<? super Data> aVar) {
            try {
                Data c10 = this.f29054b.c(this.f29053a);
                this.f29055c = c10;
                aVar.f(c10);
            } catch (FileNotFoundException e10) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e10);
                }
                aVar.d(e10);
            }
        }

        @Override // l6.d
        @NonNull
        public final k6.a e() {
            return k6.a.LOCAL;
        }

        @Override // l6.d
        public final void cancel() {
        }
    }
}
