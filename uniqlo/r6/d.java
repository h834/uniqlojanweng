package r6;

import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import l6.d;
import r6.o;

/* compiled from: ByteBufferFileLoader.java */
/* loaded from: classes.dex */
public final class d implements o<File, ByteBuffer> {

    /* compiled from: ByteBufferFileLoader.java */
    /* loaded from: classes.dex */
    public static class b implements p<File, ByteBuffer> {
        @Override // r6.p
        @NonNull
        public final o<File, ByteBuffer> b(@NonNull s sVar) {
            return new d();
        }
    }

    @Override // r6.o
    public final o.a<ByteBuffer> a(@NonNull File file, int i10, int i11, @NonNull k6.g gVar) {
        File file2 = file;
        return new o.a<>(new g7.d(file2), new a(file2));
    }

    @Override // r6.o
    public final /* bridge */ /* synthetic */ boolean b(@NonNull File file) {
        return true;
    }

    /* compiled from: ByteBufferFileLoader.java */
    /* loaded from: classes.dex */
    public static final class a implements l6.d<ByteBuffer> {

        /* renamed from: a, reason: collision with root package name */
        public final File f29045a;

        public a(File file) {
            this.f29045a = file;
        }

        @Override // l6.d
        @NonNull
        public final Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        @Override // l6.d
        public final void c(@NonNull com.bumptech.glide.h hVar, @NonNull d.a<? super ByteBuffer> aVar) {
            try {
                aVar.f(h7.a.a(this.f29045a));
            } catch (IOException e10) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e10);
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
        public final void b() {
        }

        @Override // l6.d
        public final void cancel() {
        }
    }
}
