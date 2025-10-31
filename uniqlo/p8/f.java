package p8;

import android.content.SharedPreferences;
import com.fastretailing.data.personalcheckout.entity.ScanProduct;
import ir.m;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.util.List;
import jh.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import l7.r;
import ms.j;
import org.jetbrains.annotations.NotNull;
import wq.p;

/* compiled from: StoreModePerfLocal.kt */
/* loaded from: classes.dex */
public final class f implements d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f27203a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final h f27204b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final yr.d f27205c;

    /* compiled from: StoreModePerfLocal.kt */
    /* loaded from: classes.dex */
    public static final class a extends j implements Function0<List<ScanProduct>> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<ScanProduct> invoke() {
            Object c10;
            f fVar = f.this;
            fVar.getClass();
            Type type = new e().getType();
            String string = fVar.f27203a.getString("store_mode_products", "[]");
            h hVar = fVar.f27204b;
            hVar.getClass();
            oh.a<?> aVar = oh.a.get(type);
            if (string == null) {
                c10 = null;
            } else {
                c10 = hVar.c(new StringReader(string), aVar);
            }
            Intrinsics.checkNotNullExpressionValue(c10, "fromJson(...)");
            return (List) c10;
        }
    }

    public f(@NotNull SharedPreferences preferences, @NotNull h gson) {
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.f27203a = preferences;
        this.f27204b = gson;
        this.f27205c = yr.e.a(new a());
    }

    @Override // p8.d
    @NotNull
    public final dr.h a() {
        dr.h hVar = new dr.h(new s7.c(this, 2));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // p8.d
    @NotNull
    public final m b() {
        m f10 = p.f(e());
        Intrinsics.checkNotNullExpressionValue(f10, "just(...)");
        return f10;
    }

    @Override // p8.d
    @NotNull
    public final dr.h c(@NotNull ScanProduct product) {
        Intrinsics.checkNotNullParameter(product, "product");
        dr.h hVar = new dr.h(new o7.c(1, this, product));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // p8.d
    @NotNull
    public final dr.h d(@NotNull String l2Id) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        dr.h hVar = new dr.h(new r(4, this, l2Id));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    public final List<ScanProduct> e() {
        return (List) this.f27205c.getValue();
    }

    public final void f(List<ScanProduct> list) {
        String j10 = this.f27204b.j(list);
        Intrinsics.checkNotNullExpressionValue(j10, "toJson(...)");
        a0.a.r(this.f27203a, "store_mode_products", j10);
    }
}
