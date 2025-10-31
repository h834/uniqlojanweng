package vf;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.firebase.inappmessaging.display.internal.ResizableImageView;
import com.google.firebase.inappmessaging.display.internal.layout.FiamFrameLayout;
import com.google.firebase.inappmessaging.model.MessageType;
import com.uniqlo.sg.catalogue.R;
import eg.o;
import java.util.HashMap;
import uf.n;

/* compiled from: BannerBindingWrapper.java */
/* loaded from: classes2.dex */
public final class a extends c {

    /* renamed from: d, reason: collision with root package name */
    public FiamFrameLayout f33384d;

    /* renamed from: e, reason: collision with root package name */
    public ViewGroup f33385e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f33386f;

    /* renamed from: g, reason: collision with root package name */
    public ResizableImageView f33387g;
    public TextView h;

    /* renamed from: i, reason: collision with root package name */
    public View.OnClickListener f33388i;

    public a(n nVar, LayoutInflater layoutInflater, eg.i iVar) {
        super(nVar, layoutInflater, iVar);
    }

    @Override // vf.c
    @NonNull
    public final n a() {
        return this.f33393b;
    }

    @Override // vf.c
    @NonNull
    public final View b() {
        return this.f33385e;
    }

    @Override // vf.c
    public final View.OnClickListener c() {
        return this.f33388i;
    }

    @Override // vf.c
    @NonNull
    public final ImageView d() {
        return this.f33387g;
    }

    @Override // vf.c
    @NonNull
    public final ViewGroup e() {
        return this.f33384d;
    }

    @Override // vf.c
    public final ViewTreeObserver.OnGlobalLayoutListener f(HashMap hashMap, sf.b bVar) {
        int i10;
        View inflate = this.f33394c.inflate(R.layout.banner, (ViewGroup) null);
        this.f33384d = (FiamFrameLayout) inflate.findViewById(R.id.banner_root);
        this.f33385e = (ViewGroup) inflate.findViewById(R.id.banner_content_root);
        this.f33386f = (TextView) inflate.findViewById(R.id.banner_body);
        this.f33387g = (ResizableImageView) inflate.findViewById(R.id.banner_image);
        this.h = (TextView) inflate.findViewById(R.id.banner_title);
        eg.i iVar = this.f33392a;
        if (iVar.f12937a.equals(MessageType.BANNER)) {
            eg.c cVar = (eg.c) iVar;
            if (!TextUtils.isEmpty(cVar.h)) {
                c.g(this.f33385e, cVar.h);
            }
            ResizableImageView resizableImageView = this.f33387g;
            eg.g gVar = cVar.f12920f;
            if (gVar != null && !TextUtils.isEmpty(gVar.f12933a)) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            resizableImageView.setVisibility(i10);
            o oVar = cVar.f12918d;
            if (oVar != null) {
                String str = oVar.f12946a;
                if (!TextUtils.isEmpty(str)) {
                    this.h.setText(str);
                }
                String str2 = oVar.f12947b;
                if (!TextUtils.isEmpty(str2)) {
                    this.h.setTextColor(Color.parseColor(str2));
                }
            }
            o oVar2 = cVar.f12919e;
            if (oVar2 != null) {
                String str3 = oVar2.f12946a;
                if (!TextUtils.isEmpty(str3)) {
                    this.f33386f.setText(str3);
                }
                String str4 = oVar2.f12947b;
                if (!TextUtils.isEmpty(str4)) {
                    this.f33386f.setTextColor(Color.parseColor(str4));
                }
            }
            n nVar = this.f33393b;
            int min = Math.min(nVar.f32531d.intValue(), nVar.f32530c.intValue());
            ViewGroup.LayoutParams layoutParams = this.f33384d.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -2);
            }
            layoutParams.width = min;
            this.f33384d.setLayoutParams(layoutParams);
            this.f33387g.setMaxHeight(nVar.a());
            this.f33387g.setMaxWidth(nVar.b());
            this.f33388i = bVar;
            this.f33384d.setDismissListener(bVar);
            this.f33385e.setOnClickListener((View.OnClickListener) hashMap.get(cVar.f12921g));
        }
        return null;
    }
}
