package ea;

import ea.s;
import java.util.Arrays;

/* compiled from: AutoValue_TransportContext.java */
/* loaded from: classes.dex */
public final class j extends s {

    /* renamed from: a, reason: collision with root package name */
    public final String f12668a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f12669b;

    /* renamed from: c, reason: collision with root package name */
    public final ba.e f12670c;

    /* compiled from: AutoValue_TransportContext.java */
    /* loaded from: classes.dex */
    public static final class a extends s.a {

        /* renamed from: a, reason: collision with root package name */
        public String f12671a;

        /* renamed from: b, reason: collision with root package name */
        public byte[] f12672b;

        /* renamed from: c, reason: collision with root package name */
        public ba.e f12673c;

        public final j a() {
            String str;
            if (this.f12671a == null) {
                str = " backendName";
            } else {
                str = "";
            }
            if (this.f12673c == null) {
                str = str.concat(" priority");
            }
            if (str.isEmpty()) {
                return new j(this.f12671a, this.f12672b, this.f12673c);
            }
            throw new IllegalStateException("Missing required properties:".concat(str));
        }

        public final a b(String str) {
            if (str != null) {
                this.f12671a = str;
                return this;
            }
            throw new NullPointerException("Null backendName");
        }

        public final a c(ba.e eVar) {
            if (eVar != null) {
                this.f12673c = eVar;
                return this;
            }
            throw new NullPointerException("Null priority");
        }
    }

    public j(String str, byte[] bArr, ba.e eVar) {
        this.f12668a = str;
        this.f12669b = bArr;
        this.f12670c = eVar;
    }

    @Override // ea.s
    public final String b() {
        return this.f12668a;
    }

    @Override // ea.s
    public final byte[] c() {
        return this.f12669b;
    }

    @Override // ea.s
    public final ba.e d() {
        return this.f12670c;
    }

    public final boolean equals(Object obj) {
        byte[] c10;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (this.f12668a.equals(sVar.b())) {
            if (sVar instanceof j) {
                c10 = ((j) sVar).f12669b;
            } else {
                c10 = sVar.c();
            }
            if (Arrays.equals(this.f12669b, c10) && this.f12670c.equals(sVar.d())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f12668a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f12669b)) * 1000003) ^ this.f12670c.hashCode();
    }
}
