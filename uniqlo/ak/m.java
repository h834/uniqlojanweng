package ak;

import ag.x;
import bk.a;
import gk.n;
import gk.o;
import hr.h0;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewCategoryViewModel.kt */
/* loaded from: classes2.dex */
public final class m extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final ak.a f1173p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final dm.b f1174q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final tr.b<c> f1175r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<d9.h> f1176s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<d> f1177t;

    @NotNull
    public final tr.b<Pair<String, sk.m>> u;

    /* renamed from: v, reason: collision with root package name */
    public int f1178v;

    /* renamed from: w, reason: collision with root package name */
    public String f1179w;

    /* compiled from: NewCategoryViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<Boolean, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            d9.h mVar;
            Boolean it = bool;
            Intrinsics.checkNotNullParameter(it, "it");
            tr.b<d9.h> bVar = m.this.f1176s;
            if (!it.booleanValue()) {
                mVar = new d9.l();
            } else {
                mVar = new d9.m();
            }
            bVar.c(mVar);
            return Unit.f21786a;
        }
    }

    /* compiled from: NewCategoryViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<n, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(n nVar) {
            Integer num;
            n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            tr.b<d9.h> bVar = m.this.f1176s;
            o.a aVar = it.h;
            if (aVar != null) {
                num = Integer.valueOf(aVar.getValue());
            } else {
                num = null;
            }
            bVar.c(new d9.k(num));
            return Unit.f21786a;
        }
    }

    /* compiled from: NewCategoryViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final String f1182a;

        /* renamed from: b, reason: collision with root package name */
        public final int f1183b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final List<a.c> f1184c;

        public c(String str, int i10, @NotNull List<a.c> categories) {
            Intrinsics.checkNotNullParameter(categories, "categories");
            this.f1182a = str;
            this.f1183b = i10;
            this.f1184c = categories;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.a(this.f1182a, cVar.f1182a) && this.f1183b == cVar.f1183b && Intrinsics.a(this.f1184c, cVar.f1184c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            String str = this.f1182a;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            return this.f1184c.hashCode() + x.c(this.f1183b, hashCode * 31, 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CategoryDataModel(gender=");
            sb2.append(this.f1182a);
            sb2.append(", selectedPosition=");
            sb2.append(this.f1183b);
            sb2.append(", categories=");
            return androidx.activity.b.i(sb2, this.f1184c, ")");
        }
    }

    /* compiled from: NewCategoryViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final a.c f1185a;

        /* renamed from: b, reason: collision with root package name */
        public final int f1186b;

        public d(@NotNull a.c category, int i10) {
            Intrinsics.checkNotNullParameter(category, "category");
            this.f1185a = category;
            this.f1186b = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (Intrinsics.a(this.f1185a, dVar.f1185a) && this.f1186b == dVar.f1186b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f1186b) + (this.f1185a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            return "ClickedCategory(category=" + this.f1185a + ", oldPosition=" + this.f1186b + ")";
        }
    }

    /* compiled from: NewCategoryViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<bk.a, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(bk.a aVar) {
            bk.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            m mVar = m.this;
            tr.b<c> bVar = mVar.f1175r;
            String str = mVar.f1179w;
            if (str != null) {
                bVar.c(new c(str, mVar.f1178v, it.f6836a));
                return Unit.f21786a;
            }
            Intrinsics.k("gender");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(@NotNull ak.a useCase, @NotNull dm.b searchUseCase, @NotNull wq.o observeOnScheduler) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(searchUseCase, "searchUseCase");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        this.f1173p = useCase;
        this.f1174q = searchUseCase;
        this.f1175r = androidx.activity.b.l("create(...)");
        this.f1176s = androidx.activity.b.l("create(...)");
        this.f1177t = androidx.activity.b.l("create(...)");
        this.u = androidx.activity.b.l("create(...)");
        h0 r10 = useCase.j4().r(observeOnScheduler);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        or.a.a(or.c.h(r10, null, null, new a(), 3), this.f29715i);
        h0 r11 = s().r(observeOnScheduler);
        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
        or.a.a(or.c.h(r11, null, null, new b(), 3), this.f29715i);
    }

    @Override // rj.a, androidx.lifecycle.p0
    public final void r() {
        this.f1174q.dispose();
        super.r();
    }

    public final void x(@NotNull String gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        this.f1179w = gender;
        or.a.a(or.c.h(this.f1173p.q0(gender), null, null, new e(), 3), this.f29715i);
    }
}
