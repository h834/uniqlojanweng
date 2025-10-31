package ij;

import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import com.ogaclejapan.smarttablayout.SmartTabLayout;

/* compiled from: LayoutOnboardOldButtonPartBinding.java */
/* loaded from: classes2.dex */
public abstract class or extends h1.v {

    @NonNull
    public final SmartTabLayout C;

    @NonNull
    public final Button D;

    @NonNull
    public final Button E;
    public ol.s F;

    public or(Object obj, View view, SmartTabLayout smartTabLayout, Button button, Button button2) {
        super(1, view, obj);
        this.C = smartTabLayout;
        this.D = button;
        this.E = button2;
    }

    public abstract void n0(ol.s sVar);
}
