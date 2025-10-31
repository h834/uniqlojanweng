package ek;

import com.fastretailing.data.navigation.entity.CmsContentType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class q1 extends o {

    /* renamed from: a, reason: collision with root package name */
    public final CmsContentType f13188a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13189b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f13190c;

    /* renamed from: d, reason: collision with root package name */
    public final fk.i f13191d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final r f13192e;

    public q1(CmsContentType cmsContentType, String str, Integer num, fk.i iVar, @NotNull r contentCardER) {
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f13188a = cmsContentType;
        this.f13189b = str;
        this.f13190c = num;
        this.f13191d = iVar;
        this.f13192e = contentCardER;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        if (this.f13188a == q1Var.f13188a && Intrinsics.a(this.f13189b, q1Var.f13189b) && Intrinsics.a(this.f13190c, q1Var.f13190c) && this.f13191d == q1Var.f13191d && Intrinsics.a(this.f13192e, q1Var.f13192e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int i10 = 0;
        CmsContentType cmsContentType = this.f13188a;
        if (cmsContentType == null) {
            hashCode = 0;
        } else {
            hashCode = cmsContentType.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.f13189b;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Integer num = this.f13190c;
        if (num == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = num.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        fk.i iVar = this.f13191d;
        if (iVar != null) {
            i10 = iVar.hashCode();
        }
        return this.f13192e.hashCode() + ((i13 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "TextLayoutData(type=" + this.f13188a + ", children=" + this.f13189b + ", color=" + this.f13190c + ", textAlign=" + this.f13191d + ", contentCardER=" + this.f13192e + ")";
    }
}
