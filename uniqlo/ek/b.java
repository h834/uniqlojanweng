package ek;

import com.fastretailing.data.navigation.entity.CmsContentType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b extends o {

    /* renamed from: a, reason: collision with root package name */
    public final CmsContentType f12998a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12999b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f13000c;

    /* renamed from: d, reason: collision with root package name */
    public final fk.a f13001d;

    /* renamed from: e, reason: collision with root package name */
    public final fk.c f13002e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final r f13003f;

    public b(CmsContentType cmsContentType, String str, Integer num, fk.a aVar, fk.c cVar, @NotNull r contentCardER) {
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f12998a = cmsContentType;
        this.f12999b = str;
        this.f13000c = num;
        this.f13001d = aVar;
        this.f13002e = cVar;
        this.f13003f = contentCardER;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f12998a == bVar.f12998a && Intrinsics.a(this.f12999b, bVar.f12999b) && Intrinsics.a(this.f13000c, bVar.f13000c) && this.f13001d == bVar.f13001d && this.f13002e == bVar.f13002e && Intrinsics.a(this.f13003f, bVar.f13003f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int i10 = 0;
        CmsContentType cmsContentType = this.f12998a;
        if (cmsContentType == null) {
            hashCode = 0;
        } else {
            hashCode = cmsContentType.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.f12999b;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Integer num = this.f13000c;
        if (num == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = num.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        fk.a aVar = this.f13001d;
        if (aVar == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = aVar.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        fk.c cVar = this.f13002e;
        if (cVar != null) {
            i10 = cVar.hashCode();
        }
        return this.f13003f.hashCode() + ((i14 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "AnnotationLayoutData(type=" + this.f12998a + ", children=" + this.f12999b + ", color=" + this.f13000c + ", textAlign=" + this.f13001d + ", variant=" + this.f13002e + ", contentCardER=" + this.f13003f + ")";
    }
}
