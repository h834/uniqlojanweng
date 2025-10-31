package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f30880a;

    /* renamed from: b, reason: collision with root package name */
    public final String f30881b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final m f30882c;

    /* renamed from: d, reason: collision with root package name */
    public final String f30883d;

    public b(String str, String str2, @NotNull m destination, String str3) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.f30880a = str;
        this.f30881b = str2;
        this.f30882c = destination;
        this.f30883d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.a(this.f30880a, bVar.f30880a) && Intrinsics.a(this.f30881b, bVar.f30881b) && Intrinsics.a(this.f30882c, bVar.f30882c) && Intrinsics.a(this.f30883d, bVar.f30883d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10 = 0;
        String str = this.f30880a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f30881b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int hashCode3 = (this.f30882c.hashCode() + ((i11 + hashCode2) * 31)) * 31;
        String str3 = this.f30883d;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return hashCode3 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AccordionListItemData(label=");
        sb2.append(this.f30880a);
        sb2.append(", imageUrl=");
        sb2.append(this.f30881b);
        sb2.append(", destination=");
        sb2.append(this.f30882c);
        sb2.append(", urlPath=");
        return a0.a.n(sb2, this.f30883d, ")");
    }
}
