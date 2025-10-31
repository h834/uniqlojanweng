package ek;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERBusinessModel.kt */
/* loaded from: classes2.dex */
public final class q extends l {

    /* renamed from: a, reason: collision with root package name */
    public final String f13182a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13183b;

    /* renamed from: c, reason: collision with root package name */
    public final List<n> f13184c;

    /* renamed from: d, reason: collision with root package name */
    public final List<n> f13185d;

    /* renamed from: e, reason: collision with root package name */
    public final List<n> f13186e;

    /* renamed from: f, reason: collision with root package name */
    public final List<j> f13187f;

    public q(String str, String str2, List<n> list, List<n> list2, List<n> list3, List<j> list4) {
        this.f13182a = str;
        this.f13183b = str2;
        this.f13184c = list;
        this.f13185d = list2;
        this.f13186e = list3;
        this.f13187f = list4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (Intrinsics.a(this.f13182a, qVar.f13182a) && Intrinsics.a(this.f13183b, qVar.f13183b) && Intrinsics.a(this.f13184c, qVar.f13184c) && Intrinsics.a(this.f13185d, qVar.f13185d) && Intrinsics.a(this.f13186e, qVar.f13186e) && Intrinsics.a(this.f13187f, qVar.f13187f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int i10 = 0;
        String str = this.f13182a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f13183b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<n> list = this.f13184c;
        if (list == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = list.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        List<n> list2 = this.f13185d;
        if (list2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list2.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        List<n> list3 = this.f13186e;
        if (list3 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = list3.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        List<j> list4 = this.f13187f;
        if (list4 != null) {
            i10 = list4.hashCode();
        }
        return i15 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CmsERPlpBusinessModel(categoryId=");
        sb2.append(this.f13182a);
        sb2.append(", gaCategory=");
        sb2.append(this.f13183b);
        sb2.append(", topArea=");
        sb2.append(this.f13184c);
        sb2.append(", lineupArea=");
        sb2.append(this.f13185d);
        sb2.append(", contentsArea=");
        sb2.append(this.f13186e);
        sb2.append(", categoryPathList=");
        return androidx.activity.b.i(sb2, this.f13187f, ")");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q() {
        this("", "", r6, r6, r6, r6);
        zr.b0 b0Var = zr.b0.f39229a;
    }
}
