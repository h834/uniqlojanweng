package r6;

import androidx.annotation.NonNull;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import l6.d;
import r6.o;

/* compiled from: ByteArrayLoader.java */
/* loaded from: classes.dex */
public final class b<Data> implements o<byte[], Data> {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0404b<Data> f29042a;

    /* compiled from: ByteArrayLoader.java */
    /* loaded from: classes.dex */
    public static class a implements p<byte[], ByteBuffer> {

        /* compiled from: ByteArrayLoader.java */
        /* renamed from: r6.b$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0403a implements InterfaceC0404b<ByteBuffer> {
            @Override // r6.b.InterfaceC0404b
            public final Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // r6.b.InterfaceC0404b
            public final ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // r6.p
        @NonNull
        public final o<byte[], ByteBuffer> b(@NonNull s sVar) {
            return new b(new C0403a());
        }
    }

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: r6.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0404b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    /* compiled from: ByteArrayLoader.java */
    /* loaded from: classes.dex */
    public static class d implements p<byte[], InputStream> {

        /* compiled from: ByteArrayLoader.java */
        /* loaded from: classes.dex */
        public class a implements InterfaceC0404b<InputStream> {
            @Override // r6.b.InterfaceC0404b
            public final Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // r6.b.InterfaceC0404b
            public final InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // r6.p
        @NonNull
        public final o<byte[], InputStream> b(@NonNull s sVar) {
            return new b(new a());
        }
    }

    public b(InterfaceC0404b<Data> interfaceC0404b) {
        this.f29042a = interfaceC0404b;
    }

    @Override // r6.o
    public final o.a a(@NonNull byte[] bArr, int i10, int i11, @NonNull k6.g gVar) {
        byte[] bArr2 = bArr;
        return new o.a(new g7.d(bArr2), new c(bArr2, this.f29042a));
    }

    @Override // r6.o
    public final /* bridge */ /* synthetic */ boolean b(@NonNull byte[] bArr) {
        return true;
    }

    /* compiled from: ByteArrayLoader.java */
    /* loaded from: classes.dex */
    public static class c<Data> implements l6.d<Data> {

        /* renamed from: a, reason: collision with root package name */
        public final byte[] f29043a;

        /* renamed from: b, reason: collision with root package name */
        public final InterfaceC0404b<Data> f29044b;

        public c(byte[] bArr, InterfaceC0404b<Data> interfaceC0404b) {
            this.f29043a = bArr;
            this.f29044b = interfaceC0404b;
        }

        @Override // l6.d
        @NonNull
        public final Class<Data> a() {
            return this.f29044b.a();
        }

        @Override // l6.d
        public final void c(@NonNull com.bumptech.glide.h hVar, @NonNull d.a<? super Data> aVar) {
            aVar.f(this.f29044b.b(this.f29043a));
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
