package da;

/* compiled from: AutoValue_AndroidClientInfo.java */
/* loaded from: classes.dex */
public final class c extends a {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f11862a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11863b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11864c;

    /* renamed from: d, reason: collision with root package name */
    public final String f11865d;

    /* renamed from: e, reason: collision with root package name */
    public final String f11866e;

    /* renamed from: f, reason: collision with root package name */
    public final String f11867f;

    /* renamed from: g, reason: collision with root package name */
    public final String f11868g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final String f11869i;

    /* renamed from: j, reason: collision with root package name */
    public final String f11870j;

    /* renamed from: k, reason: collision with root package name */
    public final String f11871k;

    /* renamed from: l, reason: collision with root package name */
    public final String f11872l;

    public c(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f11862a = num;
        this.f11863b = str;
        this.f11864c = str2;
        this.f11865d = str3;
        this.f11866e = str4;
        this.f11867f = str5;
        this.f11868g = str6;
        this.h = str7;
        this.f11869i = str8;
        this.f11870j = str9;
        this.f11871k = str10;
        this.f11872l = str11;
    }

    @Override // da.a
    public final String a() {
        return this.f11872l;
    }

    @Override // da.a
    public final String b() {
        return this.f11870j;
    }

    @Override // da.a
    public final String c() {
        return this.f11865d;
    }

    @Override // da.a
    public final String d() {
        return this.h;
    }

    @Override // da.a
    public final String e() {
        return this.f11864c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        Integer num = this.f11862a;
        if (num != null ? num.equals(aVar.l()) : aVar.l() == null) {
            String str = this.f11863b;
            if (str != null ? str.equals(aVar.i()) : aVar.i() == null) {
                String str2 = this.f11864c;
                if (str2 != null ? str2.equals(aVar.e()) : aVar.e() == null) {
                    String str3 = this.f11865d;
                    if (str3 != null ? str3.equals(aVar.c()) : aVar.c() == null) {
                        String str4 = this.f11866e;
                        if (str4 != null ? str4.equals(aVar.k()) : aVar.k() == null) {
                            String str5 = this.f11867f;
                            if (str5 != null ? str5.equals(aVar.j()) : aVar.j() == null) {
                                String str6 = this.f11868g;
                                if (str6 != null ? str6.equals(aVar.g()) : aVar.g() == null) {
                                    String str7 = this.h;
                                    if (str7 != null ? str7.equals(aVar.d()) : aVar.d() == null) {
                                        String str8 = this.f11869i;
                                        if (str8 != null ? str8.equals(aVar.f()) : aVar.f() == null) {
                                            String str9 = this.f11870j;
                                            if (str9 != null ? str9.equals(aVar.b()) : aVar.b() == null) {
                                                String str10 = this.f11871k;
                                                if (str10 != null ? str10.equals(aVar.h()) : aVar.h() == null) {
                                                    String str11 = this.f11872l;
                                                    if (str11 == null) {
                                                        if (aVar.a() == null) {
                                                            return true;
                                                        }
                                                    } else if (str11.equals(aVar.a())) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // da.a
    public final String f() {
        return this.f11869i;
    }

    @Override // da.a
    public final String g() {
        return this.f11868g;
    }

    @Override // da.a
    public final String h() {
        return this.f11871k;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int hashCode11;
        int i10 = 0;
        Integer num = this.f11862a;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = (hashCode ^ 1000003) * 1000003;
        String str = this.f11863b;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 ^ hashCode2) * 1000003;
        String str2 = this.f11864c;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 ^ hashCode3) * 1000003;
        String str3 = this.f11865d;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i14 = (i13 ^ hashCode4) * 1000003;
        String str4 = this.f11866e;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i15 = (i14 ^ hashCode5) * 1000003;
        String str5 = this.f11867f;
        if (str5 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str5.hashCode();
        }
        int i16 = (i15 ^ hashCode6) * 1000003;
        String str6 = this.f11868g;
        if (str6 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str6.hashCode();
        }
        int i17 = (i16 ^ hashCode7) * 1000003;
        String str7 = this.h;
        if (str7 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str7.hashCode();
        }
        int i18 = (i17 ^ hashCode8) * 1000003;
        String str8 = this.f11869i;
        if (str8 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str8.hashCode();
        }
        int i19 = (i18 ^ hashCode9) * 1000003;
        String str9 = this.f11870j;
        if (str9 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str9.hashCode();
        }
        int i20 = (i19 ^ hashCode10) * 1000003;
        String str10 = this.f11871k;
        if (str10 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str10.hashCode();
        }
        int i21 = (i20 ^ hashCode11) * 1000003;
        String str11 = this.f11872l;
        if (str11 != null) {
            i10 = str11.hashCode();
        }
        return i10 ^ i21;
    }

    @Override // da.a
    public final String i() {
        return this.f11863b;
    }

    @Override // da.a
    public final String j() {
        return this.f11867f;
    }

    @Override // da.a
    public final String k() {
        return this.f11866e;
    }

    @Override // da.a
    public final Integer l() {
        return this.f11862a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb2.append(this.f11862a);
        sb2.append(", model=");
        sb2.append(this.f11863b);
        sb2.append(", hardware=");
        sb2.append(this.f11864c);
        sb2.append(", device=");
        sb2.append(this.f11865d);
        sb2.append(", product=");
        sb2.append(this.f11866e);
        sb2.append(", osBuild=");
        sb2.append(this.f11867f);
        sb2.append(", manufacturer=");
        sb2.append(this.f11868g);
        sb2.append(", fingerprint=");
        sb2.append(this.h);
        sb2.append(", locale=");
        sb2.append(this.f11869i);
        sb2.append(", country=");
        sb2.append(this.f11870j);
        sb2.append(", mccMnc=");
        sb2.append(this.f11871k);
        sb2.append(", applicationBuild=");
        return a0.a.n(sb2, this.f11872l, "}");
    }
}
