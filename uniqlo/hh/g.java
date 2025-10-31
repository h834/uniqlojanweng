package hh;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SettingsCache.kt */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f15813a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f15814b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f15815c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f15816d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f15817e;

    public g(Boolean bool, Double d5, Integer num, Integer num2, Long l10) {
        this.f15813a = bool;
        this.f15814b = d5;
        this.f15815c = num;
        this.f15816d = num2;
        this.f15817e = l10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (Intrinsics.a(this.f15813a, gVar.f15813a) && Intrinsics.a(this.f15814b, gVar.f15814b) && Intrinsics.a(this.f15815c, gVar.f15815c) && Intrinsics.a(this.f15816d, gVar.f15816d) && Intrinsics.a(this.f15817e, gVar.f15817e)) {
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
        Boolean bool = this.f15813a;
        if (bool == null) {
            hashCode = 0;
        } else {
            hashCode = bool.hashCode();
        }
        int i11 = hashCode * 31;
        Double d5 = this.f15814b;
        if (d5 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = d5.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Integer num = this.f15815c;
        if (num == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = num.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Integer num2 = this.f15816d;
        if (num2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = num2.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Long l10 = this.f15817e;
        if (l10 != null) {
            i10 = l10.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public final String toString() {
        return "SessionConfigs(sessionEnabled=" + this.f15813a + ", sessionSamplingRate=" + this.f15814b + ", sessionRestartTimeout=" + this.f15815c + ", cacheDuration=" + this.f15816d + ", cacheUpdatedTime=" + this.f15817e + ')';
    }
}
