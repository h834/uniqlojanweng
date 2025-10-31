package o7;

import android.content.SharedPreferences;
import com.fastretailing.data.barcodereader.entity.BarcodeHistory;
import ir.m;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.util.List;
import jh.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;
import wq.p;

/* compiled from: BarcodeReaderSharedPrefLocal.kt */
/* loaded from: classes.dex */
public final class d implements o7.a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f25632a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final h f25633b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final yr.d f25634c;

    /* compiled from: BarcodeReaderSharedPrefLocal.kt */
    /* loaded from: classes.dex */
    public static final class a extends j implements Function0<List<BarcodeHistory>> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<BarcodeHistory> invoke() {
            Object c10;
            d dVar = d.this;
            dVar.getClass();
            Type type = new e().getType();
            String string = dVar.f25632a.getString("barcode_reader_products", "[]");
            h hVar = dVar.f25633b;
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

    public d(@NotNull SharedPreferences preferences, @NotNull h gson) {
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.f25632a = preferences;
        this.f25633b = gson;
        this.f25634c = yr.e.a(new a());
    }

    @Override // o7.a
    @NotNull
    public final dr.h a(@NotNull BarcodeHistory product) {
        Intrinsics.checkNotNullParameter(product, "product");
        dr.h hVar = new dr.h(new c(0, this, product));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // o7.a
    @NotNull
    public final m b() {
        m f10 = p.f((List) this.f25634c.getValue());
        Intrinsics.checkNotNullExpressionValue(f10, "just(...)");
        return f10;
    }

    @Override // o7.a
    @NotNull
    public final dr.h c() {
        dr.h hVar = new dr.h(new b(this, 0));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }
}
