package po;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import androidx.fragment.app.q0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: SearchSuggestionAdapter.kt */
/* loaded from: classes2.dex */
public final class s extends q0 {

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final Context f27886j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public List<im.i> f27887k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(@NotNull Context context, @NotNull h0 fm2) {
        super(fm2, 1);
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f27886j = context;
        this.f27887k = b0.f39229a;
    }

    @Override // c5.a
    public final int c() {
        return this.f27887k.size();
    }

    @Override // c5.a
    public final CharSequence e(int i10) {
        im.i iVar = this.f27887k.get(i10);
        Context context = this.f27886j;
        if (context != null) {
            return context.getString(iVar.f17085a);
        }
        iVar.getClass();
        return null;
    }

    @Override // androidx.fragment.app.q0
    @NotNull
    public final Fragment m(int i10) {
        im.i iVar = this.f27887k.get(i10);
        int i11 = u.f27888l0;
        t listType = iVar.f17086b;
        Intrinsics.checkNotNullParameter(listType, "listType");
        u uVar = new u();
        Bundle bundle = new Bundle();
        bundle.putSerializable("search_suggestion_items", listType);
        uVar.k0(bundle);
        return uVar;
    }

    public final void n(@NotNull List<im.i> tabItems) {
        Intrinsics.checkNotNullParameter(tabItems, "tabItems");
        this.f27887k = tabItems;
        h();
    }
}
