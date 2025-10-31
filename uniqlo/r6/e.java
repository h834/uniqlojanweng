package r6;

import android.util.Base64;
import androidx.annotation.NonNull;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import l6.d;
import r6.o;

/* compiled from: DataUrlLoader.java */
/* loaded from: classes.dex */
public final class e<Model, Data> implements o<Model, Data> {

    /* renamed from: a, reason: collision with root package name */
    public final a<Data> f29046a;

    /* compiled from: DataUrlLoader.java */
    /* loaded from: classes.dex */
    public interface a<Data> {
    }

    /* compiled from: DataUrlLoader.java */
    /* loaded from: classes.dex */
    public static final class c<Model> implements p<Model, InputStream> {

        /* renamed from: a, reason: collision with root package name */
        public final a f29050a = new a();

        /* compiled from: DataUrlLoader.java */
        /* loaded from: classes.dex */
        public class a implements a<InputStream> {
            public final ByteArrayInputStream a(String str) {
                if (str.startsWith("data:image")) {
                    int indexOf = str.indexOf(44);
                    if (indexOf != -1) {
                        if (str.substring(0, indexOf).endsWith(";base64")) {
                            return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                        }
                        throw new IllegalArgumentException("Not a base64 image data URL.");
                    }
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                throw new IllegalArgumentException("Not a valid image data URL.");
            }
        }

        @Override // r6.p
        @NonNull
        public final o<Model, InputStream> b(@NonNull s sVar) {
            return new e(this.f29050a);
        }
    }

    public e(c.a aVar) {
        this.f29046a = aVar;
    }

    @Override // r6.o
    public final o.a<Data> a(@NonNull Model model, int i10, int i11, @NonNull k6.g gVar) {
        return new o.a<>(new g7.d(model), new b(model.toString(), this.f29046a));
    }

    @Override // r6.o
    public final boolean b(@NonNull Model model) {
        return model.toString().startsWith("data:image");
    }

    /* compiled from: DataUrlLoader.java */
    /* loaded from: classes.dex */
    public static final class b<Data> implements l6.d<Data> {

        /* renamed from: a, reason: collision with root package name */
        public final String f29047a;

        /* renamed from: b, reason: collision with root package name */
        public final a<Data> f29048b;

        /* renamed from: c, reason: collision with root package name */
        public ByteArrayInputStream f29049c;

        public b(String str, a<Data> aVar) {
            this.f29047a = str;
            this.f29048b = aVar;
        }

        @Override // l6.d
        @NonNull
        public final Class<Data> a() {
            this.f29048b.getClass();
            return InputStream.class;
        }

        @Override // l6.d
        public final void b() {
            try {
                a<Data> aVar = this.f29048b;
                ByteArrayInputStream byteArrayInputStream = this.f29049c;
                ((c.a) aVar).getClass();
                byteArrayInputStream.close();
            } catch (IOException unused) {
            }
        }

        @Override // l6.d
        public final void c(@NonNull com.bumptech.glide.h hVar, @NonNull d.a<? super Data> aVar) {
            try {
                ByteArrayInputStream a10 = ((c.a) this.f29048b).a(this.f29047a);
                this.f29049c = a10;
                aVar.f(a10);
            } catch (IllegalArgumentException e10) {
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
