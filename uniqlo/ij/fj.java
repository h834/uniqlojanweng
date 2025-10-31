package ij;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* compiled from: DialogEnablePushNotificationBinding.java */
/* loaded from: classes2.dex */
public abstract class fj extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final Button C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final CheckBox E;

    @NonNull
    public final Button F;
    public xn.h G;

    public fj(Object obj, View view, Button button, ImageView imageView, CheckBox checkBox, Button button2) {
        super(0, view, obj);
        this.C = button;
        this.D = imageView;
        this.E = checkBox;
        this.F = button2;
    }

    public abstract void n0(xn.h hVar);
}
