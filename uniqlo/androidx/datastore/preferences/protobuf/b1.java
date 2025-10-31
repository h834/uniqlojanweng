package androidx.datastore.preferences.protobuf;

/* compiled from: RawMessageInfo.java */
/* loaded from: classes.dex */
public final class b1 implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public final o0 f3085a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3086b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f3087c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3088d;

    public b1(w wVar, String str, Object[] objArr) {
        this.f3085a = wVar;
        this.f3086b = str;
        this.f3087c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f3088d = charAt;
            return;
        }
        int i10 = charAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char charAt2 = str.charAt(i11);
            if (charAt2 >= 55296) {
                i10 |= (charAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            } else {
                this.f3088d = i10 | (charAt2 << i12);
                return;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final boolean a() {
        if ((this.f3088d & 2) == 2) {
            return true;
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final o0 b() {
        return this.f3085a;
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final y0 c() {
        if ((this.f3088d & 1) == 1) {
            return y0.PROTO2;
        }
        return y0.PROTO3;
    }

    public final Object[] d() {
        return this.f3087c;
    }

    public final String e() {
        return this.f3086b;
    }
}
