package on;

import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import androidx.fragment.app.q0;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoritePagerAdapter.kt */
/* loaded from: classes2.dex */
public final class c extends q0 {

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final Resources f26719j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull h0 fm2, @NotNull Resources resources) {
        super(fm2, 0);
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.f26719j = resources;
    }

    @Override // c5.a
    public final int c() {
        return 1;
    }

    @Override // c5.a
    @NotNull
    public final CharSequence e(int i10) {
        String string = this.f26719j.getString(R.string.text_product);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // androidx.fragment.app.q0
    @NotNull
    public final Fragment m(int i10) {
        return new d();
    }
}
