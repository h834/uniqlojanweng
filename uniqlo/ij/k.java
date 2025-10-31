package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;

/* compiled from: ActivityOnboardingBinding.java */
/* loaded from: classes2.dex */
public abstract class k extends h1.v {

    @NonNull
    public final mr C;

    @NonNull
    public final or D;

    @NonNull
    public final ViewPager E;
    public ol.s F;

    public k(Object obj, View view, mr mrVar, or orVar, ViewPager viewPager) {
        super(2, view, obj);
        this.C = mrVar;
        this.D = orVar;
        this.E = viewPager;
    }

    public abstract void n0(ol.s sVar);
}
