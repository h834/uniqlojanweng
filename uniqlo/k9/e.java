package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Bank.kt */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("bankType")
    private final s f20670a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("bankCode")
    private final String f20671b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("bankName")
    private final String f20672c;

    /* renamed from: d, reason: collision with root package name */
    @kh.b("variant")
    private final String f20673d;

    /* renamed from: e, reason: collision with root package name */
    @kh.b("regulationURL")
    private final String f20674e;

    public final String a() {
        return this.f20671b;
    }

    public final String b() {
        return this.f20672c;
    }

    public final s c() {
        return this.f20670a;
    }

    public final String d() {
        return this.f20674e;
    }

    public final String e() {
        return this.f20673d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f20670a == eVar.f20670a && Intrinsics.a(this.f20671b, eVar.f20671b) && Intrinsics.a(this.f20672c, eVar.f20672c) && Intrinsics.a(this.f20673d, eVar.f20673d) && Intrinsics.a(this.f20674e, eVar.f20674e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        s sVar = this.f20670a;
        int i10 = 0;
        if (sVar == null) {
            hashCode = 0;
        } else {
            hashCode = sVar.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.f20671b;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.f20672c;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.f20673d;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.f20674e;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Bank(bankType=");
        sb2.append(this.f20670a);
        sb2.append(", bankCode=");
        sb2.append(this.f20671b);
        sb2.append(", bankName=");
        sb2.append(this.f20672c);
        sb2.append(", variant=");
        sb2.append(this.f20673d);
        sb2.append(", termsUrl=");
        return androidx.activity.b.h(sb2, this.f20674e, ')');
    }
}
