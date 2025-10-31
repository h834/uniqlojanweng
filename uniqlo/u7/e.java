package u7;

import ag.x;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBodyER.kt */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("_type")
    private final String f32257a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("gaCategory")
    private final String f32258b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("gaLabel")
    private final String f32259c;

    /* renamed from: d, reason: collision with root package name */
    @kh.b("genderTabs")
    private final List<d> f32260d;

    /* renamed from: e, reason: collision with root package name */
    @kh.b("floatingTickers")
    private final List<c> f32261e;

    /* renamed from: f, reason: collision with root package name */
    @kh.b("children")
    private final List<f> f32262f;

    public final List<f> a() {
        return this.f32262f;
    }

    public final List<c> b() {
        return this.f32261e;
    }

    public final List<d> c() {
        return this.f32260d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (Intrinsics.a(this.f32257a, eVar.f32257a) && Intrinsics.a(this.f32258b, eVar.f32258b) && Intrinsics.a(this.f32259c, eVar.f32259c) && Intrinsics.a(this.f32260d, eVar.f32260d) && Intrinsics.a(this.f32261e, eVar.f32261e) && Intrinsics.a(this.f32262f, eVar.f32262f)) {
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
        String str = this.f32257a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f32258b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f32259c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        List<d> list = this.f32260d;
        if (list == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        List<c> list2 = this.f32261e;
        if (list2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = list2.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        List<f> list3 = this.f32262f;
        if (list3 != null) {
            i10 = list3.hashCode();
        }
        return i15 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HomeBodyER(type=");
        sb2.append(this.f32257a);
        sb2.append(", gaCategory=");
        sb2.append(this.f32258b);
        sb2.append(", gaLabel=");
        sb2.append(this.f32259c);
        sb2.append(", genderTabs=");
        sb2.append(this.f32260d);
        sb2.append(", floatingTickers=");
        sb2.append(this.f32261e);
        sb2.append(", components=");
        return x.j(sb2, this.f32262f, ')');
    }
}
