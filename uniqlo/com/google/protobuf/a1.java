package com.google.protobuf;

/* compiled from: RawMessageInfo.java */
/* loaded from: classes2.dex */
public final class a1 implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final n0 f10331a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10332b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f10333c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10334d;

    public a1(u uVar, String str, Object[] objArr) {
        this.f10331a = uVar;
        this.f10332b = str;
        this.f10333c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f10334d = charAt;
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
                this.f10334d = i10 | (charAt2 << i12);
                return;
            }
        }
    }

    @Override // com.google.protobuf.l0
    public final boolean a() {
        if ((this.f10334d & 2) == 2) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.l0
    public final n0 b() {
        return this.f10331a;
    }

    @Override // com.google.protobuf.l0
    public final x0 c() {
        int i10 = this.f10334d;
        if ((i10 & 1) != 0) {
            return x0.PROTO2;
        }
        if ((i10 & 4) == 4) {
            return x0.EDITIONS;
        }
        return x0.PROTO3;
    }

    public final Object[] d() {
        return this.f10333c;
    }

    public final String e() {
        return this.f10332b;
    }
}
