package vf;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import java.util.HashMap;
import mp.t;
import n0.a;
import uf.n;

/* compiled from: BindingWrapper.java */
/* loaded from: classes2.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final eg.i f33392a;

    /* renamed from: b, reason: collision with root package name */
    public final n f33393b;

    /* renamed from: c, reason: collision with root package name */
    public final LayoutInflater f33394c;

    public c(n nVar, LayoutInflater layoutInflater, eg.i iVar) {
        this.f33393b = nVar;
        this.f33394c = layoutInflater;
        this.f33392a = iVar;
    }

    public static void g(ViewGroup viewGroup, String str) {
        if (viewGroup != null && !TextUtils.isEmpty(str)) {
            try {
                viewGroup.setBackgroundColor(Color.parseColor(str));
            } catch (IllegalArgumentException e10) {
                t.C("Error parsing background color: " + e10.toString() + " color: " + str);
            }
        }
    }

    public static void h(Button button, eg.d dVar) {
        String str = dVar.f12922a.f12947b;
        String str2 = dVar.f12923b;
        try {
            Drawable background = button.getBackground();
            a.b.g(background, Color.parseColor(str2));
            button.setBackground(background);
        } catch (IllegalArgumentException e10) {
            t.C("Error parsing background color: " + e10.toString());
        }
        button.setText(dVar.f12922a.f12946a);
        button.setTextColor(Color.parseColor(str));
    }

    @NonNull
    public n a() {
        return this.f33393b;
    }

    @NonNull
    public abstract View b();

    public View.OnClickListener c() {
        return null;
    }

    @NonNull
    public abstract ImageView d();

    @NonNull
    public abstract ViewGroup e();

    public abstract ViewTreeObserver.OnGlobalLayoutListener f(HashMap hashMap, sf.b bVar);
}
