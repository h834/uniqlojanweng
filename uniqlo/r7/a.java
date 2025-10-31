package r7;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CertonaDataCollector.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f29122a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29123b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29124c;

    /* renamed from: d, reason: collision with root package name */
    public final String f29125d;

    public a() {
        this(null, null, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f29122a, aVar.f29122a) && Intrinsics.a(this.f29123b, aVar.f29123b) && Intrinsics.a(this.f29124c, aVar.f29124c) && Intrinsics.a(this.f29125d, aVar.f29125d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int i10 = 0;
        String str = this.f29122a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f29123b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f29124c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f29125d;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CertonaData(url=");
        sb2.append(this.f29122a);
        sb2.append(", event=");
        sb2.append(this.f29123b);
        sb2.append(", itemId=");
        sb2.append(this.f29124c);
        sb2.append(", categoryId=");
        return androidx.activity.b.h(sb2, this.f29125d, ')');
    }

    public a(String str, String str2, String str3, String str4) {
        this.f29122a = str;
        this.f29123b = str2;
        this.f29124c = str3;
        this.f29125d = str4;
    }
}
