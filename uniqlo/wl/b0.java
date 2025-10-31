package wl;

import com.fastretailing.data.collection.entity.BackInStock;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductUseCase.kt */
/* loaded from: classes2.dex */
public interface b0 extends gk.d0 {

    /* compiled from: ProductUseCase.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f34377a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f34378b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f34379c;

        /* renamed from: d, reason: collision with root package name */
        public final String f34380d;

        /* renamed from: e, reason: collision with root package name */
        public final Integer f34381e;

        /* renamed from: f, reason: collision with root package name */
        public final Boolean f34382f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final String f34383g;

        @NotNull
        public final String h;

        /* renamed from: i, reason: collision with root package name */
        public final Boolean f34384i;

        /* renamed from: j, reason: collision with root package name */
        public final Boolean f34385j;

        public a(@NotNull String eventId, @NotNull String scheme, String str, Integer num, Boolean bool, @NotNull String screenType, @NotNull String gender, Boolean bool2, Boolean bool3) {
            Intrinsics.checkNotNullParameter("product", "screen");
            Intrinsics.checkNotNullParameter(eventId, "eventId");
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            Intrinsics.checkNotNullParameter(screenType, "screenType");
            Intrinsics.checkNotNullParameter(gender, "gender");
            this.f34377a = "product";
            this.f34378b = eventId;
            this.f34379c = scheme;
            this.f34380d = str;
            this.f34381e = num;
            this.f34382f = bool;
            this.f34383g = screenType;
            this.h = gender;
            this.f34384i = bool2;
            this.f34385j = bool3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f34377a, aVar.f34377a) && Intrinsics.a(this.f34378b, aVar.f34378b) && Intrinsics.a(this.f34379c, aVar.f34379c) && Intrinsics.a(this.f34380d, aVar.f34380d) && Intrinsics.a(this.f34381e, aVar.f34381e) && Intrinsics.a(this.f34382f, aVar.f34382f) && Intrinsics.a(this.f34383g, aVar.f34383g) && Intrinsics.a(this.h, aVar.h) && Intrinsics.a(this.f34384i, aVar.f34384i) && Intrinsics.a(this.f34385j, aVar.f34385j)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int hashCode4;
            int d5 = a0.a.d(this.f34379c, a0.a.d(this.f34378b, this.f34377a.hashCode() * 31, 31), 31);
            int i10 = 0;
            String str = this.f34380d;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = (d5 + hashCode) * 31;
            Integer num = this.f34381e;
            if (num == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = num.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            Boolean bool = this.f34382f;
            if (bool == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = bool.hashCode();
            }
            int d10 = a0.a.d(this.h, a0.a.d(this.f34383g, (i12 + hashCode3) * 31, 31), 31);
            Boolean bool2 = this.f34384i;
            if (bool2 == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = bool2.hashCode();
            }
            int i13 = (d10 + hashCode4) * 31;
            Boolean bool3 = this.f34385j;
            if (bool3 != null) {
                i10 = bool3.hashCode();
            }
            return i13 + i10;
        }

        @NotNull
        public final String toString() {
            return "RecommendationRequest(screen=" + this.f34377a + ", eventId=" + this.f34378b + ", scheme=" + this.f34379c + ", itemIds=" + this.f34380d + ", limit=" + this.f34381e + ", isDiscountFilter=" + this.f34382f + ", screenType=" + this.f34383g + ", gender=" + this.h + ", isNewFilter=" + this.f34384i + ", isLimitedOffer=" + this.f34385j + ")";
        }
    }

    @NotNull
    wq.j<xl.b> C();

    @NotNull
    hr.f0 D(String str);

    void D0();

    @NotNull
    hr.f0 D4();

    @NotNull
    wq.b F(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, String str5, String str6, String str7);

    @NotNull
    wq.b G(@NotNull String str, @NotNull String str2, String str3, String str4, String str5);

    void G2(@NotNull a aVar);

    @NotNull
    hr.f0 H1();

    @NotNull
    hr.f0 K4();

    @NotNull
    hr.f0 L3();

    @NotNull
    hr.a0 M1();

    void O();

    @NotNull
    hr.a0 P4();

    @NotNull
    wq.j<Boolean> Q();

    void T2(@NotNull String str, @NotNull String str2, @NotNull String str3, float f10, @NotNull String str4, int i10, String str5, String str6, String str7, String str8, @NotNull String str9, String str10, String str11, String str12, @NotNull String str13);

    @NotNull
    hr.a0 T3();

    @NotNull
    hr.a0 U();

    void V1(String str, List<String> list);

    @NotNull
    wq.j<xl.a1> V4();

    void X1(@NotNull String str);

    void Y0(y8.a aVar);

    void Y3(@NotNull wm.i iVar);

    @NotNull
    hr.a0 Y4();

    @NotNull
    wq.j<Boolean> Z0();

    @NotNull
    hr.a0 a2();

    @NotNull
    wq.j<Pair<List<xl.m1>, gk.l>> b4();

    void c0();

    @NotNull
    String d();

    @NotNull
    hr.a0 d0();

    void d4(String str, @NotNull List<String> list, String str2, @NotNull gk.l lVar);

    void e0(@NotNull String str);

    @NotNull
    wq.b f(@NotNull String str, @NotNull String str2);

    @NotNull
    wq.j<String> h();

    @NotNull
    hr.a0 h1();

    @NotNull
    hr.a0 h2();

    @NotNull
    wq.j<Boolean> i0();

    @NotNull
    hr.a0 i1();

    void k(boolean z10);

    void k5(@NotNull wm.i iVar);

    void l(@NotNull String str, String str2);

    @NotNull
    hr.f0 n4();

    @NotNull
    hr.f0 o5();

    @NotNull
    hr.a0 p5();

    @NotNull
    hr.a0 q4();

    @NotNull
    wq.j<xl.z0> q5();

    void s5(@NotNull BackInStock backInStock);

    @NotNull
    hr.p u3();

    @NotNull
    hr.a0 v();

    @NotNull
    wq.j<xl.y> w3();

    @NotNull
    dr.o w4(int i10, int i11, @NotNull gm.a aVar);

    @NotNull
    hr.i0 x0();
}
