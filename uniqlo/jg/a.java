package jg;

import jg.d;

/* compiled from: AutoValue_InstallationResponse.java */
/* loaded from: classes2.dex */
public final class a extends d {

    /* renamed from: a, reason: collision with root package name */
    public final String f18018a;

    /* renamed from: b, reason: collision with root package name */
    public final String f18019b;

    /* renamed from: c, reason: collision with root package name */
    public final String f18020c;

    /* renamed from: d, reason: collision with root package name */
    public final f f18021d;

    /* renamed from: e, reason: collision with root package name */
    public final d.a f18022e;

    public a(String str, String str2, String str3, f fVar, d.a aVar) {
        this.f18018a = str;
        this.f18019b = str2;
        this.f18020c = str3;
        this.f18021d = fVar;
        this.f18022e = aVar;
    }

    @Override // jg.d
    public final f a() {
        return this.f18021d;
    }

    @Override // jg.d
    public final String b() {
        return this.f18019b;
    }

    @Override // jg.d
    public final String c() {
        return this.f18020c;
    }

    @Override // jg.d
    public final d.a d() {
        return this.f18022e;
    }

    @Override // jg.d
    public final String e() {
        return this.f18018a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.f18018a;
        if (str != null ? str.equals(dVar.e()) : dVar.e() == null) {
            String str2 = this.f18019b;
            if (str2 != null ? str2.equals(dVar.b()) : dVar.b() == null) {
                String str3 = this.f18020c;
                if (str3 != null ? str3.equals(dVar.c()) : dVar.c() == null) {
                    f fVar = this.f18021d;
                    if (fVar != null ? fVar.equals(dVar.a()) : dVar.a() == null) {
                        d.a aVar = this.f18022e;
                        if (aVar == null) {
                            if (dVar.d() == null) {
                                return true;
                            }
                        } else if (aVar.equals(dVar.d())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int i10 = 0;
        String str = this.f18018a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode ^ 1000003) * 1000003;
        String str2 = this.f18019b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 ^ hashCode2) * 1000003;
        String str3 = this.f18020c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 ^ hashCode3) * 1000003;
        f fVar = this.f18021d;
        if (fVar == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = fVar.hashCode();
        }
        int i14 = (i13 ^ hashCode4) * 1000003;
        d.a aVar = this.f18022e;
        if (aVar != null) {
            i10 = aVar.hashCode();
        }
        return i10 ^ i14;
    }

    public final String toString() {
        return "InstallationResponse{uri=" + this.f18018a + ", fid=" + this.f18019b + ", refreshToken=" + this.f18020c + ", authToken=" + this.f18021d + ", responseCode=" + this.f18022e + "}";
    }
}
