package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import xd.n0;
import xd.o0;
import xd.t;

/* compiled from: MediaItem.java */
/* loaded from: classes.dex */
public final class k implements androidx.media3.common.d {

    /* renamed from: i, reason: collision with root package name */
    public static final k f4008i = new a().a();

    /* renamed from: p, reason: collision with root package name */
    public static final String f4009p = d2.y.G(0);

    /* renamed from: q, reason: collision with root package name */
    public static final String f4010q = d2.y.G(1);

    /* renamed from: r, reason: collision with root package name */
    public static final String f4011r = d2.y.G(2);

    /* renamed from: s, reason: collision with root package name */
    public static final String f4012s = d2.y.G(3);

    /* renamed from: t, reason: collision with root package name */
    public static final String f4013t = d2.y.G(4);
    public static final a2.b u = new a2.b(2);

    /* renamed from: a, reason: collision with root package name */
    public final String f4014a;

    /* renamed from: b, reason: collision with root package name */
    public final g f4015b;

    /* renamed from: c, reason: collision with root package name */
    public final e f4016c;

    /* renamed from: d, reason: collision with root package name */
    public final l f4017d;

    /* renamed from: e, reason: collision with root package name */
    public final c f4018e;

    /* renamed from: f, reason: collision with root package name */
    public final h f4019f;

    /* compiled from: MediaItem.java */
    /* loaded from: classes.dex */
    public static class b implements androidx.media3.common.d {

        /* renamed from: f, reason: collision with root package name */
        public static final c f4031f = new c(new a());

        /* renamed from: i, reason: collision with root package name */
        public static final String f4032i = d2.y.G(0);

        /* renamed from: p, reason: collision with root package name */
        public static final String f4033p = d2.y.G(1);

        /* renamed from: q, reason: collision with root package name */
        public static final String f4034q = d2.y.G(2);

        /* renamed from: r, reason: collision with root package name */
        public static final String f4035r = d2.y.G(3);

        /* renamed from: s, reason: collision with root package name */
        public static final String f4036s = d2.y.G(4);

        /* renamed from: t, reason: collision with root package name */
        public static final a2.c f4037t = new a2.c(2);

        /* renamed from: a, reason: collision with root package name */
        public final long f4038a;

        /* renamed from: b, reason: collision with root package name */
        public final long f4039b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f4040c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f4041d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f4042e;

        public b(a aVar) {
            this.f4038a = aVar.f4043a;
            this.f4039b = aVar.f4044b;
            this.f4040c = aVar.f4045c;
            this.f4041d = aVar.f4046d;
            this.f4042e = aVar.f4047e;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f4038a == bVar.f4038a && this.f4039b == bVar.f4039b && this.f4040c == bVar.f4040c && this.f4041d == bVar.f4041d && this.f4042e == bVar.f4042e) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            long j10 = this.f4038a;
            int i10 = ((int) (j10 ^ (j10 >>> 32))) * 31;
            long j11 = this.f4039b;
            return ((((((i10 + ((int) ((j11 >>> 32) ^ j11))) * 31) + (this.f4040c ? 1 : 0)) * 31) + (this.f4041d ? 1 : 0)) * 31) + (this.f4042e ? 1 : 0);
        }

        /* compiled from: MediaItem.java */
        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            public long f4043a;

            /* renamed from: b, reason: collision with root package name */
            public long f4044b;

            /* renamed from: c, reason: collision with root package name */
            public boolean f4045c;

            /* renamed from: d, reason: collision with root package name */
            public boolean f4046d;

            /* renamed from: e, reason: collision with root package name */
            public boolean f4047e;

            public a() {
                this.f4044b = Long.MIN_VALUE;
            }

            public a(c cVar) {
                this.f4043a = cVar.f4038a;
                this.f4044b = cVar.f4039b;
                this.f4045c = cVar.f4040c;
                this.f4046d = cVar.f4041d;
                this.f4047e = cVar.f4042e;
            }
        }
    }

    /* compiled from: MediaItem.java */
    @Deprecated
    /* loaded from: classes.dex */
    public static final class c extends b {
        public static final c u = new c(new b.a());

        public c(b.a aVar) {
            super(aVar);
        }
    }

    /* compiled from: MediaItem.java */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a, reason: collision with root package name */
        public final Uri f4079a;

        /* renamed from: b, reason: collision with root package name */
        public final String f4080b;

        /* renamed from: c, reason: collision with root package name */
        public final d f4081c;

        /* renamed from: d, reason: collision with root package name */
        public final List<a2.o> f4082d;

        /* renamed from: e, reason: collision with root package name */
        public final String f4083e;

        /* renamed from: f, reason: collision with root package name */
        public final xd.t<j> f4084f;

        /* renamed from: g, reason: collision with root package name */
        public final Object f4085g;

        public f() {
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(Uri uri, String str, d dVar, List list, String str2, xd.t tVar, Object obj) {
            this.f4079a = uri;
            this.f4080b = str;
            this.f4081c = dVar;
            this.f4082d = list;
            this.f4083e = str2;
            this.f4084f = tVar;
            t.b bVar = xd.t.f35504b;
            t.a aVar = new t.a();
            for (int i10 = 0; i10 < tVar.size(); i10++) {
                j jVar = (j) tVar.get(i10);
                jVar.getClass();
                aVar.b(new i(new j.a(jVar)));
            }
            aVar.e();
            this.f4085g = obj;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            if (this.f4079a.equals(fVar.f4079a) && d2.y.a(this.f4080b, fVar.f4080b) && d2.y.a(this.f4081c, fVar.f4081c) && d2.y.a(null, null) && this.f4082d.equals(fVar.f4082d) && d2.y.a(this.f4083e, fVar.f4083e) && this.f4084f.equals(fVar.f4084f) && d2.y.a(this.f4085g, fVar.f4085g)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int hashCode4 = this.f4079a.hashCode() * 31;
            int i10 = 0;
            String str = this.f4080b;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = (hashCode4 + hashCode) * 31;
            d dVar = this.f4081c;
            if (dVar == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = dVar.hashCode();
            }
            int hashCode5 = (this.f4082d.hashCode() + ((((i11 + hashCode2) * 31) + 0) * 31)) * 31;
            String str2 = this.f4083e;
            if (str2 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str2.hashCode();
            }
            int hashCode6 = (this.f4084f.hashCode() + ((hashCode5 + hashCode3) * 31)) * 31;
            Object obj = this.f4085g;
            if (obj != null) {
                i10 = obj.hashCode();
            }
            return hashCode6 + i10;
        }
    }

    /* compiled from: MediaItem.java */
    @Deprecated
    /* loaded from: classes.dex */
    public static final class g extends f {
        public g(Uri uri, String str, d dVar, List list, String str2, xd.t tVar, Object obj) {
            super(uri, str, dVar, list, str2, tVar, obj);
        }
    }

    /* compiled from: MediaItem.java */
    /* loaded from: classes.dex */
    public static final class h implements androidx.media3.common.d {

        /* renamed from: c, reason: collision with root package name */
        public static final h f4086c = new h(new a());

        /* renamed from: d, reason: collision with root package name */
        public static final String f4087d = d2.y.G(0);

        /* renamed from: e, reason: collision with root package name */
        public static final String f4088e = d2.y.G(1);

        /* renamed from: f, reason: collision with root package name */
        public static final String f4089f = d2.y.G(2);

        /* renamed from: i, reason: collision with root package name */
        public static final a2.j f4090i = new a2.j(1);

        /* renamed from: a, reason: collision with root package name */
        public final Uri f4091a;

        /* renamed from: b, reason: collision with root package name */
        public final String f4092b;

        /* compiled from: MediaItem.java */
        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            public Uri f4093a;

            /* renamed from: b, reason: collision with root package name */
            public String f4094b;

            /* renamed from: c, reason: collision with root package name */
            public Bundle f4095c;
        }

        public h(a aVar) {
            this.f4091a = aVar.f4093a;
            this.f4092b = aVar.f4094b;
            Bundle bundle = aVar.f4095c;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            if (d2.y.a(this.f4091a, hVar.f4091a) && d2.y.a(this.f4092b, hVar.f4092b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int i10 = 0;
            Uri uri = this.f4091a;
            if (uri == null) {
                hashCode = 0;
            } else {
                hashCode = uri.hashCode();
            }
            int i11 = hashCode * 31;
            String str = this.f4092b;
            if (str != null) {
                i10 = str.hashCode();
            }
            return i11 + i10;
        }
    }

    /* compiled from: MediaItem.java */
    @Deprecated
    /* loaded from: classes.dex */
    public static final class i extends j {
        public i(j.a aVar) {
            super(aVar);
        }
    }

    /* compiled from: MediaItem.java */
    /* loaded from: classes.dex */
    public static class j {

        /* renamed from: a, reason: collision with root package name */
        public final Uri f4096a;

        /* renamed from: b, reason: collision with root package name */
        public final String f4097b;

        /* renamed from: c, reason: collision with root package name */
        public final String f4098c;

        /* renamed from: d, reason: collision with root package name */
        public final int f4099d;

        /* renamed from: e, reason: collision with root package name */
        public final int f4100e;

        /* renamed from: f, reason: collision with root package name */
        public final String f4101f;

        /* renamed from: g, reason: collision with root package name */
        public final String f4102g;

        /* compiled from: MediaItem.java */
        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            public final Uri f4103a;

            /* renamed from: b, reason: collision with root package name */
            public final String f4104b;

            /* renamed from: c, reason: collision with root package name */
            public final String f4105c;

            /* renamed from: d, reason: collision with root package name */
            public final int f4106d;

            /* renamed from: e, reason: collision with root package name */
            public final int f4107e;

            /* renamed from: f, reason: collision with root package name */
            public final String f4108f;

            /* renamed from: g, reason: collision with root package name */
            public final String f4109g;

            public a(j jVar) {
                this.f4103a = jVar.f4096a;
                this.f4104b = jVar.f4097b;
                this.f4105c = jVar.f4098c;
                this.f4106d = jVar.f4099d;
                this.f4107e = jVar.f4100e;
                this.f4108f = jVar.f4101f;
                this.f4109g = jVar.f4102g;
            }
        }

        public j(a aVar) {
            this.f4096a = aVar.f4103a;
            this.f4097b = aVar.f4104b;
            this.f4098c = aVar.f4105c;
            this.f4099d = aVar.f4106d;
            this.f4100e = aVar.f4107e;
            this.f4101f = aVar.f4108f;
            this.f4102g = aVar.f4109g;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            if (this.f4096a.equals(jVar.f4096a) && d2.y.a(this.f4097b, jVar.f4097b) && d2.y.a(this.f4098c, jVar.f4098c) && this.f4099d == jVar.f4099d && this.f4100e == jVar.f4100e && d2.y.a(this.f4101f, jVar.f4101f) && d2.y.a(this.f4102g, jVar.f4102g)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int hashCode4 = this.f4096a.hashCode() * 31;
            int i10 = 0;
            String str = this.f4097b;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = (hashCode4 + hashCode) * 31;
            String str2 = this.f4098c;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (((((i11 + hashCode2) * 31) + this.f4099d) * 31) + this.f4100e) * 31;
            String str3 = this.f4101f;
            if (str3 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str3.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            String str4 = this.f4102g;
            if (str4 != null) {
                i10 = str4.hashCode();
            }
            return i13 + i10;
        }
    }

    public k(String str, c cVar, g gVar, e eVar, l lVar, h hVar) {
        this.f4014a = str;
        this.f4015b = gVar;
        this.f4016c = eVar;
        this.f4017d = lVar;
        this.f4018e = cVar;
        this.f4019f = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (d2.y.a(this.f4014a, kVar.f4014a) && this.f4018e.equals(kVar.f4018e) && d2.y.a(this.f4015b, kVar.f4015b) && d2.y.a(this.f4016c, kVar.f4016c) && d2.y.a(this.f4017d, kVar.f4017d) && d2.y.a(this.f4019f, kVar.f4019f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = this.f4014a.hashCode() * 31;
        g gVar = this.f4015b;
        if (gVar != null) {
            i10 = gVar.hashCode();
        } else {
            i10 = 0;
        }
        return this.f4019f.hashCode() + ((this.f4017d.hashCode() + ((this.f4018e.hashCode() + ((this.f4016c.hashCode() + ((hashCode + i10) * 31)) * 31)) * 31)) * 31);
    }

    /* compiled from: MediaItem.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final UUID f4048a;

        /* renamed from: b, reason: collision with root package name */
        public final Uri f4049b;

        /* renamed from: c, reason: collision with root package name */
        public final xd.u<String, String> f4050c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f4051d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f4052e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f4053f;

        /* renamed from: g, reason: collision with root package name */
        public final xd.t<Integer> f4054g;
        public final byte[] h;

        public d(a aVar) {
            boolean z10;
            byte[] bArr;
            boolean z11 = aVar.f4060f;
            Uri uri = aVar.f4056b;
            if (z11 && uri == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            ac.g.i(z10);
            UUID uuid = aVar.f4055a;
            uuid.getClass();
            this.f4048a = uuid;
            this.f4049b = uri;
            this.f4050c = aVar.f4057c;
            this.f4051d = aVar.f4058d;
            this.f4053f = z11;
            this.f4052e = aVar.f4059e;
            this.f4054g = aVar.f4061g;
            byte[] bArr2 = aVar.h;
            if (bArr2 != null) {
                bArr = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                bArr = null;
            }
            this.h = bArr;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f4048a.equals(dVar.f4048a) && d2.y.a(this.f4049b, dVar.f4049b) && d2.y.a(this.f4050c, dVar.f4050c) && this.f4051d == dVar.f4051d && this.f4053f == dVar.f4053f && this.f4052e == dVar.f4052e && this.f4054g.equals(dVar.f4054g) && Arrays.equals(this.h, dVar.h)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i10;
            int hashCode = this.f4048a.hashCode() * 31;
            Uri uri = this.f4049b;
            if (uri != null) {
                i10 = uri.hashCode();
            } else {
                i10 = 0;
            }
            return Arrays.hashCode(this.h) + ((this.f4054g.hashCode() + ((((((((this.f4050c.hashCode() + ((hashCode + i10) * 31)) * 31) + (this.f4051d ? 1 : 0)) * 31) + (this.f4053f ? 1 : 0)) * 31) + (this.f4052e ? 1 : 0)) * 31)) * 31);
        }

        /* compiled from: MediaItem.java */
        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            public final UUID f4055a;

            /* renamed from: b, reason: collision with root package name */
            public final Uri f4056b;

            /* renamed from: c, reason: collision with root package name */
            public final xd.u<String, String> f4057c;

            /* renamed from: d, reason: collision with root package name */
            public final boolean f4058d;

            /* renamed from: e, reason: collision with root package name */
            public final boolean f4059e;

            /* renamed from: f, reason: collision with root package name */
            public final boolean f4060f;

            /* renamed from: g, reason: collision with root package name */
            public final xd.t<Integer> f4061g;
            public final byte[] h;

            public a() {
                this.f4057c = o0.f35472i;
                t.b bVar = xd.t.f35504b;
                this.f4061g = n0.f35468e;
            }

            public a(d dVar) {
                this.f4055a = dVar.f4048a;
                this.f4056b = dVar.f4049b;
                this.f4057c = dVar.f4050c;
                this.f4058d = dVar.f4051d;
                this.f4059e = dVar.f4052e;
                this.f4060f = dVar.f4053f;
                this.f4061g = dVar.f4054g;
                this.h = dVar.h;
            }
        }
    }

    /* compiled from: MediaItem.java */
    /* loaded from: classes.dex */
    public static final class e implements androidx.media3.common.d {

        /* renamed from: f, reason: collision with root package name */
        public static final e f4062f = new e(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f);

        /* renamed from: i, reason: collision with root package name */
        public static final String f4063i = d2.y.G(0);

        /* renamed from: p, reason: collision with root package name */
        public static final String f4064p = d2.y.G(1);

        /* renamed from: q, reason: collision with root package name */
        public static final String f4065q = d2.y.G(2);

        /* renamed from: r, reason: collision with root package name */
        public static final String f4066r = d2.y.G(3);

        /* renamed from: s, reason: collision with root package name */
        public static final String f4067s = d2.y.G(4);

        /* renamed from: t, reason: collision with root package name */
        public static final a2.d f4068t = new a2.d(1);

        /* renamed from: a, reason: collision with root package name */
        public final long f4069a;

        /* renamed from: b, reason: collision with root package name */
        public final long f4070b;

        /* renamed from: c, reason: collision with root package name */
        public final long f4071c;

        /* renamed from: d, reason: collision with root package name */
        public final float f4072d;

        /* renamed from: e, reason: collision with root package name */
        public final float f4073e;

        @Deprecated
        public e(long j10, long j11, long j12, float f10, float f11) {
            this.f4069a = j10;
            this.f4070b = j11;
            this.f4071c = j12;
            this.f4072d = f10;
            this.f4073e = f11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (this.f4069a == eVar.f4069a && this.f4070b == eVar.f4070b && this.f4071c == eVar.f4071c && this.f4072d == eVar.f4072d && this.f4073e == eVar.f4073e) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i10;
            long j10 = this.f4069a;
            long j11 = this.f4070b;
            int i11 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f4071c;
            int i12 = (i11 + ((int) ((j12 >>> 32) ^ j12))) * 31;
            float f10 = this.f4072d;
            int i13 = 0;
            if (f10 != 0.0f) {
                i10 = Float.floatToIntBits(f10);
            } else {
                i10 = 0;
            }
            int i14 = (i12 + i10) * 31;
            float f11 = this.f4073e;
            if (f11 != 0.0f) {
                i13 = Float.floatToIntBits(f11);
            }
            return i14 + i13;
        }

        /* compiled from: MediaItem.java */
        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            public long f4074a;

            /* renamed from: b, reason: collision with root package name */
            public long f4075b;

            /* renamed from: c, reason: collision with root package name */
            public long f4076c;

            /* renamed from: d, reason: collision with root package name */
            public float f4077d;

            /* renamed from: e, reason: collision with root package name */
            public float f4078e;

            public a() {
                this.f4074a = -9223372036854775807L;
                this.f4075b = -9223372036854775807L;
                this.f4076c = -9223372036854775807L;
                this.f4077d = -3.4028235E38f;
                this.f4078e = -3.4028235E38f;
            }

            public a(e eVar) {
                this.f4074a = eVar.f4069a;
                this.f4075b = eVar.f4070b;
                this.f4076c = eVar.f4071c;
                this.f4077d = eVar.f4072d;
                this.f4078e = eVar.f4073e;
            }
        }
    }

    /* compiled from: MediaItem.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public String f4020a;

        /* renamed from: b, reason: collision with root package name */
        public Uri f4021b;

        /* renamed from: c, reason: collision with root package name */
        public final String f4022c;

        /* renamed from: d, reason: collision with root package name */
        public final b.a f4023d;

        /* renamed from: e, reason: collision with root package name */
        public d.a f4024e;

        /* renamed from: f, reason: collision with root package name */
        public final List<a2.o> f4025f;

        /* renamed from: g, reason: collision with root package name */
        public String f4026g;
        public xd.t<j> h;

        /* renamed from: i, reason: collision with root package name */
        public Object f4027i;

        /* renamed from: j, reason: collision with root package name */
        public final l f4028j;

        /* renamed from: k, reason: collision with root package name */
        public e.a f4029k;

        /* renamed from: l, reason: collision with root package name */
        public final h f4030l;

        public a() {
            this.f4023d = new b.a();
            this.f4024e = new d.a();
            this.f4025f = Collections.emptyList();
            this.h = n0.f35468e;
            this.f4029k = new e.a();
            this.f4030l = h.f4086c;
        }

        public final k a() {
            boolean z10;
            g gVar;
            d.a aVar = this.f4024e;
            if (aVar.f4056b != null && aVar.f4055a == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            ac.g.i(z10);
            Uri uri = this.f4021b;
            d dVar = null;
            if (uri != null) {
                String str = this.f4022c;
                d.a aVar2 = this.f4024e;
                if (aVar2.f4055a != null) {
                    dVar = new d(aVar2);
                }
                gVar = new g(uri, str, dVar, this.f4025f, this.f4026g, this.h, this.f4027i);
            } else {
                gVar = null;
            }
            String str2 = this.f4020a;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            b.a aVar3 = this.f4023d;
            aVar3.getClass();
            c cVar = new c(aVar3);
            e.a aVar4 = this.f4029k;
            aVar4.getClass();
            e eVar = new e(aVar4.f4074a, aVar4.f4075b, aVar4.f4076c, aVar4.f4077d, aVar4.f4078e);
            l lVar = this.f4028j;
            if (lVar == null) {
                lVar = l.Q;
            }
            return new k(str3, cVar, gVar, eVar, lVar, this.f4030l);
        }

        public a(k kVar) {
            this();
            d.a aVar;
            c cVar = kVar.f4018e;
            cVar.getClass();
            this.f4023d = new b.a(cVar);
            this.f4020a = kVar.f4014a;
            this.f4028j = kVar.f4017d;
            e eVar = kVar.f4016c;
            eVar.getClass();
            this.f4029k = new e.a(eVar);
            this.f4030l = kVar.f4019f;
            g gVar = kVar.f4015b;
            if (gVar != null) {
                this.f4026g = gVar.f4083e;
                this.f4022c = gVar.f4080b;
                this.f4021b = gVar.f4079a;
                this.f4025f = gVar.f4082d;
                this.h = gVar.f4084f;
                this.f4027i = gVar.f4085g;
                d dVar = gVar.f4081c;
                if (dVar != null) {
                    aVar = new d.a(dVar);
                } else {
                    aVar = new d.a();
                }
                this.f4024e = aVar;
            }
        }
    }
}
