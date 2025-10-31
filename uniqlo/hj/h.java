package hj;

import ag.x;
import android.app.Application;
import hj.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppsFlyerManager.kt */
/* loaded from: classes2.dex */
public final class h implements b {
    @Override // hj.b
    public final void a(@NotNull String productId, @NotNull String productName) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productName, "productName");
    }

    @Override // hj.b
    public final void b(@NotNull String searchText, @NotNull ArrayList productNames) {
        Intrinsics.checkNotNullParameter(productNames, "productNames");
        Intrinsics.checkNotNullParameter(searchText, "searchText");
    }

    @Override // hj.b
    public final void c(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // hj.b
    public final void f(@NotNull String str, int i10, @NotNull String str2, @NotNull String str3, float f10) {
        x.l(str, "currency", str2, "productName", str3, "productId");
    }

    @Override // hj.b
    public final void h(@NotNull List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
    }

    @Override // hj.b
    public final void k(@NotNull a.C0211a event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // hj.b
    public final void l(@NotNull String productName, @NotNull String productId) {
        Intrinsics.checkNotNullParameter(productName, "productName");
        Intrinsics.checkNotNullParameter(productId, "productId");
    }

    @Override // hj.b
    public final void d() {
    }

    @Override // hj.b
    public final void e() {
    }

    @Override // hj.b
    public final void g() {
    }

    @Override // hj.b
    public final void i() {
    }

    @Override // hj.b
    public final void j() {
    }
}
