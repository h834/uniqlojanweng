package v0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewGroup.kt */
/* loaded from: classes.dex */
public final class k0 implements Sequence<View> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f32871a;

    public k0(LinearLayout linearLayout) {
        this.f32871a = linearLayout;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public final Iterator<View> iterator() {
        ViewGroup viewGroup = this.f32871a;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        return new l0(viewGroup);
    }
}
