package d9;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.design.paging.PagingAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StickyHeaderManager.kt */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final RecyclerView f11811a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final q f11812b;

    /* renamed from: c, reason: collision with root package name */
    public final ViewGroup f11813c;

    /* renamed from: d, reason: collision with root package name */
    public View f11814d;

    public r(@NotNull RecyclerView recyclerView, @NotNull PagingAdapter stickyHeaderHandler, LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(stickyHeaderHandler, "stickyHeaderHandler");
        this.f11811a = recyclerView;
        this.f11812b = stickyHeaderHandler;
        this.f11813c = linearLayout;
    }
}
