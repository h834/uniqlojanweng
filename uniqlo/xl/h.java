package xl;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f35903a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f35904b;

    /* renamed from: c, reason: collision with root package name */
    public final Map<String, j> f35905c;

    public h(String str, Boolean bool, LinkedHashMap linkedHashMap) {
        this.f35903a = str;
        this.f35904b = bool;
        this.f35905c = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (Intrinsics.a(this.f35903a, hVar.f35903a) && Intrinsics.a(this.f35904b, hVar.f35904b) && Intrinsics.a(this.f35905c, hVar.f35905c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10 = 0;
        String str = this.f35903a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        Boolean bool = this.f35904b;
        if (bool == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bool.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Map<String, j> map = this.f35905c;
        if (map != null) {
            i10 = map.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        return "ComingSoonColor(code=" + this.f35903a + ", colorComingSoonFlag=" + this.f35904b + ", sizes=" + this.f35905c + ")";
    }
}
