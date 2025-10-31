package ij;

import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager2.widget.ViewPager2;

/* compiled from: ActivityNewOnboardingBinding.java */
/* loaded from: classes2.dex */
public abstract class i extends h1.v {

    @NonNull
    public final Toolbar C;

    @NonNull
    public final Button D;

    @NonNull
    public final ViewPager2 E;
    public ol.e F;

    public i(Object obj, View view, Toolbar toolbar, Button button, ViewPager2 viewPager2) {
        super(2, view, obj);
        this.C = toolbar;
        this.D = button;
        this.E = viewPager2;
    }

    public abstract void n0(ol.e eVar);
}
