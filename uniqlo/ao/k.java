package ao;

import android.content.res.Resources;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class k implements d9.g<i> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final ql.i f6130a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6131b;

    public k(@NotNull ql.i viewModel, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.f6130a = viewModel;
        this.f6131b = resources.getInteger(R.integer.message_history_list_column_num);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> a() {
        return new d9.b(R.layout.cell_order_status_empty, 1);
    }

    @Override // d9.g
    public final gp.i<?> b() {
        return null;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> c(@NotNull d9.k status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new ep.i(this.f6130a);
    }

    @Override // d9.g
    public final int d() {
        return this.f6131b;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> f() {
        return new d9.a(R.layout.cell_message_placeholder, this.f6131b);
    }

    @Override // d9.g
    public final gp.i g(i iVar) {
        i content = iVar;
        Intrinsics.checkNotNullParameter(content, "content");
        if (content instanceof h) {
            return new g(this.f6130a, (h) content);
        }
        if (content instanceof p) {
            return new o();
        }
        return new d9.b(R.layout.cell_message_empty, 1);
    }
}
