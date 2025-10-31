package xl;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final String f35927a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f35928b;

    /* renamed from: c, reason: collision with root package name */
    public final Map<String, i> f35929c;

    public j(String str, Boolean bool, LinkedHashMap linkedHashMap) {
        this.f35927a = str;
        this.f35928b = bool;
        this.f35929c = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (Intrinsics.a(this.f35927a, jVar.f35927a) && Intrinsics.a(this.f35928b, jVar.f35928b) && Intrinsics.a(this.f35929c, jVar.f35929c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10 = 0;
        String str = this.f35927a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        Boolean bool = this.f35928b;
        if (bool == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bool.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Map<String, i> map = this.f35929c;
        if (map != null) {
            i10 = map.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        return "ComingSoonSize(code=" + this.f35927a + ", sizeComingSoonFlag=" + this.f35928b + ", plds=" + this.f35929c + ")";
    }
}
