package ij;

import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: FragmentNotificationSettingBinding.java */
/* loaded from: classes2.dex */
public abstract class cn extends h1.v {
    public static final /* synthetic */ int G = 0;

    @NonNull
    public final Button C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final RecyclerView E;

    @NonNull
    public final Toolbar F;

    public cn(Object obj, View view, Button button, ConstraintLayout constraintLayout, RecyclerView recyclerView, Toolbar toolbar) {
        super(0, view, obj);
        this.C = button;
        this.D = constraintLayout;
        this.E = recyclerView;
        this.F = toolbar;
    }
}
