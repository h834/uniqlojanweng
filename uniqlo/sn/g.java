package sn;

import android.widget.LinearLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBottomNavigationHelper.kt */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinearLayout f31183a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f31184b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f31185c;

    public g(@NotNull LinearLayout navigationView) {
        Intrinsics.checkNotNullParameter(navigationView, "navigationView");
        this.f31183a = navigationView;
    }

    public final void a() {
        if (this.f31185c) {
            return;
        }
        boolean z10 = this.f31184b;
        LinearLayout linearLayout = this.f31183a;
        if (z10) {
            linearLayout.setTranslationY(linearLayout.getHeight());
            this.f31185c = true;
        } else {
            this.f31185c = true;
            linearLayout.animate().translationY(linearLayout.getHeight()).setDuration(150L);
        }
    }

    public final void b() {
        if (!this.f31184b && this.f31185c) {
            this.f31185c = false;
            this.f31183a.animate().translationY(0.0f).setDuration(150L);
        }
    }
}
