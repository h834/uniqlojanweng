package zl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductRankingListUseCase.kt */
/* loaded from: classes2.dex */
public interface g2 extends i0 {

    /* compiled from: ProductRankingListUseCase.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f38629a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f38630b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f38631c;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final String f38632d;

        public a(int i10, @NotNull String name, @NotNull String genderKey, boolean z10) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(genderKey, "genderKey");
            this.f38629a = i10;
            this.f38630b = name;
            this.f38631c = z10;
            this.f38632d = genderKey;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f38629a == aVar.f38629a && Intrinsics.a(this.f38630b, aVar.f38630b) && this.f38631c == aVar.f38631c && Intrinsics.a(this.f38632d, aVar.f38632d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f38632d.hashCode() + a0.f.d(this.f38631c, a0.a.d(this.f38630b, Integer.hashCode(this.f38629a) * 31, 31), 31);
        }

        @NotNull
        public final String toString() {
            return "Gender(genderId=" + this.f38629a + ", name=" + this.f38630b + ", selected=" + this.f38631c + ", genderKey=" + this.f38632d + ")";
        }
    }

    void E3(Boolean bool, Boolean bool2, Boolean bool3, @NotNull String str, String str2, @NotNull String str3);

    @NotNull
    hr.f0 Q4(@NotNull String str, String str2);

    @NotNull
    String d();

    @NotNull
    wq.b f(@NotNull String str, @NotNull String str2);

    @NotNull
    hr.f0 l0();
}
