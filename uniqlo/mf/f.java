package mf;

import androidx.annotation.NonNull;
import com.facebook.stetho.common.Utf8Charset;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.encoders.EncodingException;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import mf.d;

/* compiled from: ProtobufDataEncoderContext.java */
/* loaded from: classes2.dex */
public final class f implements jf.d {

    /* renamed from: f, reason: collision with root package name */
    public static final Charset f23180f = Charset.forName(Utf8Charset.NAME);

    /* renamed from: g, reason: collision with root package name */
    public static final jf.b f23181g;
    public static final jf.b h;

    /* renamed from: i, reason: collision with root package name */
    public static final e f23182i;

    /* renamed from: a, reason: collision with root package name */
    public OutputStream f23183a;

    /* renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, jf.c<?>> f23184b;

    /* renamed from: c, reason: collision with root package name */
    public final Map<Class<?>, jf.e<?>> f23185c;

    /* renamed from: d, reason: collision with root package name */
    public final jf.c<Object> f23186d;

    /* renamed from: e, reason: collision with root package name */
    public final h f23187e = new h(this);

    /* compiled from: ProtobufDataEncoderContext.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23188a;

        static {
            int[] iArr = new int[d.a.values().length];
            f23188a = iArr;
            try {
                iArr[d.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23188a[d.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23188a[d.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [mf.e] */
    static {
        d.a aVar = d.a.DEFAULT;
        mf.a aVar2 = new mf.a(1, aVar);
        HashMap hashMap = new HashMap();
        hashMap.put(d.class, aVar2);
        f23181g = new jf.b("key", androidx.activity.b.k(hashMap));
        mf.a aVar3 = new mf.a(2, aVar);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(d.class, aVar3);
        h = new jf.b("value", androidx.activity.b.k(hashMap2));
        f23182i = new jf.c() { // from class: mf.e
            @Override // jf.a
            public final void a(Object obj, jf.d dVar) {
                Map.Entry entry = (Map.Entry) obj;
                jf.d dVar2 = dVar;
                dVar2.e(f.f23181g, entry.getKey());
                dVar2.e(f.h, entry.getValue());
            }
        };
    }

    public f(ByteArrayOutputStream byteArrayOutputStream, Map map, Map map2, jf.c cVar) {
        this.f23183a = byteArrayOutputStream;
        this.f23184b = map;
        this.f23185c = map2;
        this.f23186d = cVar;
    }

    public static int k(jf.b bVar) {
        d dVar = (d) ((Annotation) bVar.f18017b.get(d.class));
        if (dVar != null) {
            return ((mf.a) dVar).f23177a;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    @Override // jf.d
    @NonNull
    public final jf.d a(@NonNull jf.b bVar, boolean z10) {
        h(bVar, z10 ? 1 : 0, true);
        return this;
    }

    @Override // jf.d
    @NonNull
    public final jf.d b(@NonNull jf.b bVar, long j10) {
        i(bVar, j10, true);
        return this;
    }

    @Override // jf.d
    @NonNull
    public final jf.d c(@NonNull jf.b bVar, double d5) {
        g(bVar, d5, true);
        return this;
    }

    @Override // jf.d
    @NonNull
    public final jf.d d(@NonNull jf.b bVar, int i10) {
        h(bVar, i10, true);
        return this;
    }

    @Override // jf.d
    @NonNull
    public final jf.d e(@NonNull jf.b bVar, Object obj) {
        f(bVar, obj, true);
        return this;
    }

    public final f f(@NonNull jf.b bVar, Object obj, boolean z10) {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z10 && charSequence.length() == 0) {
                return this;
            }
            l((k(bVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f23180f);
            l(bytes.length);
            this.f23183a.write(bytes);
            return this;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                f(bVar, it.next(), false);
            }
            return this;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                j(f23182i, bVar, (Map.Entry) it2.next(), false);
            }
            return this;
        }
        if (obj instanceof Double) {
            g(bVar, ((Double) obj).doubleValue(), z10);
            return this;
        }
        if (obj instanceof Float) {
            float floatValue = ((Float) obj).floatValue();
            if (!z10 || floatValue != 0.0f) {
                l((k(bVar) << 3) | 5);
                this.f23183a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
            }
            return this;
        }
        if (obj instanceof Number) {
            i(bVar, ((Number) obj).longValue(), z10);
            return this;
        }
        if (obj instanceof Boolean) {
            h(bVar, ((Boolean) obj).booleanValue() ? 1 : 0, z10);
            return this;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z10 && bArr.length == 0) {
                return this;
            }
            l((k(bVar) << 3) | 2);
            l(bArr.length);
            this.f23183a.write(bArr);
            return this;
        }
        jf.c<?> cVar = this.f23184b.get(obj.getClass());
        if (cVar != null) {
            j(cVar, bVar, obj, z10);
            return this;
        }
        jf.e<?> eVar = this.f23185c.get(obj.getClass());
        if (eVar != null) {
            h hVar = this.f23187e;
            hVar.f23193a = false;
            hVar.f23195c = bVar;
            hVar.f23194b = z10;
            eVar.a(obj, hVar);
            return this;
        }
        if (obj instanceof c) {
            h(bVar, ((c) obj).getNumber(), true);
            return this;
        }
        if (obj instanceof Enum) {
            h(bVar, ((Enum) obj).ordinal(), true);
            return this;
        }
        j(this.f23186d, bVar, obj, z10);
        return this;
    }

    public final void g(@NonNull jf.b bVar, double d5, boolean z10) {
        if (z10 && d5 == 0.0d) {
            return;
        }
        l((k(bVar) << 3) | 1);
        this.f23183a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d5).array());
    }

    public final void h(@NonNull jf.b bVar, int i10, boolean z10) {
        if (z10 && i10 == 0) {
            return;
        }
        d dVar = (d) ((Annotation) bVar.f18017b.get(d.class));
        if (dVar != null) {
            mf.a aVar = (mf.a) dVar;
            int i11 = a.f23188a[aVar.f23178b.ordinal()];
            int i12 = aVar.f23177a;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 == 3) {
                        l((i12 << 3) | 5);
                        this.f23183a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i10).array());
                        return;
                    }
                    return;
                }
                l(i12 << 3);
                l((i10 << 1) ^ (i10 >> 31));
                return;
            }
            l(i12 << 3);
            l(i10);
            return;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    public final void i(@NonNull jf.b bVar, long j10, boolean z10) {
        if (z10 && j10 == 0) {
            return;
        }
        d dVar = (d) ((Annotation) bVar.f18017b.get(d.class));
        if (dVar != null) {
            mf.a aVar = (mf.a) dVar;
            int i10 = a.f23188a[aVar.f23178b.ordinal()];
            int i11 = aVar.f23177a;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        l((i11 << 3) | 1);
                        this.f23183a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j10).array());
                        return;
                    }
                    return;
                }
                l(i11 << 3);
                m((j10 >> 63) ^ (j10 << 1));
                return;
            }
            l(i11 << 3);
            m(j10);
            return;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    public final void j(jf.c cVar, jf.b bVar, Object obj, boolean z10) {
        b bVar2 = new b();
        try {
            OutputStream outputStream = this.f23183a;
            this.f23183a = bVar2;
            try {
                cVar.a(obj, this);
                this.f23183a = outputStream;
                long j10 = bVar2.f23179a;
                bVar2.close();
                if (z10 && j10 == 0) {
                    return;
                }
                l((k(bVar) << 3) | 2);
                m(j10);
                cVar.a(obj, this);
            } catch (Throwable th2) {
                this.f23183a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                bVar2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public final void l(int i10) {
        while ((i10 & (-128)) != 0) {
            this.f23183a.write((i10 & ModuleDescriptor.MODULE_VERSION) | 128);
            i10 >>>= 7;
        }
        this.f23183a.write(i10 & ModuleDescriptor.MODULE_VERSION);
    }

    public final void m(long j10) {
        while (((-128) & j10) != 0) {
            this.f23183a.write((((int) j10) & ModuleDescriptor.MODULE_VERSION) | 128);
            j10 >>>= 7;
        }
        this.f23183a.write(((int) j10) & ModuleDescriptor.MODULE_VERSION);
    }
}
