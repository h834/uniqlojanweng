package vf;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.firebase.inappmessaging.display.internal.layout.FiamRelativeLayout;
import com.google.firebase.inappmessaging.model.MessageType;
import com.uniqlo.sg.catalogue.R;
import eg.j;
import eg.o;
import java.util.HashMap;
import uf.n;

/* compiled from: ModalBindingWrapper.java */
/* loaded from: classes2.dex */
public final class h extends c {

    /* renamed from: d, reason: collision with root package name */
    public FiamRelativeLayout f33416d;

    /* renamed from: e, reason: collision with root package name */
    public ViewGroup f33417e;

    /* renamed from: f, reason: collision with root package name */
    public ScrollView f33418f;

    /* renamed from: g, reason: collision with root package name */
    public Button f33419g;
    public View h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f33420i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f33421j;

    /* renamed from: k, reason: collision with root package name */
    public TextView f33422k;

    /* renamed from: l, reason: collision with root package name */
    public j f33423l;

    /* renamed from: m, reason: collision with root package name */
    public final a f33424m;

    /* compiled from: ModalBindingWrapper.java */
    /* loaded from: classes2.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            h.this.f33420i.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    public h(n nVar, LayoutInflater layoutInflater, eg.i iVar) {
        super(nVar, layoutInflater, iVar);
        this.f33424m = new a();
    }

    @Override // vf.c
    @NonNull
    public final n a() {
        return this.f33393b;
    }

    @Override // vf.c
    @NonNull
    public final View b() {
        return this.f33417e;
    }

    @Override // vf.c
    @NonNull
    public final ImageView d() {
        return this.f33420i;
    }

    @Override // vf.c
    @NonNull
    public final ViewGroup e() {
        return this.f33416d;
    }

    @Override // vf.c
    @NonNull
    public final ViewTreeObserver.OnGlobalLayoutListener f(HashMap hashMap, sf.b bVar) {
        eg.a aVar;
        eg.d dVar;
        View inflate = this.f33394c.inflate(R.layout.modal, (ViewGroup) null);
        this.f33418f = (ScrollView) inflate.findViewById(R.id.body_scroll);
        this.f33419g = (Button) inflate.findViewById(R.id.button);
        this.h = inflate.findViewById(R.id.collapse_button);
        this.f33420i = (ImageView) inflate.findViewById(R.id.image_view);
        this.f33421j = (TextView) inflate.findViewById(R.id.message_body);
        this.f33422k = (TextView) inflate.findViewById(R.id.message_title);
        this.f33416d = (FiamRelativeLayout) inflate.findViewById(R.id.modal_root);
        this.f33417e = (ViewGroup) inflate.findViewById(R.id.modal_content_root);
        eg.i iVar = this.f33392a;
        if (iVar.f12937a.equals(MessageType.MODAL)) {
            j jVar = (j) iVar;
            this.f33423l = jVar;
            eg.g gVar = jVar.f12942f;
            if (gVar != null && !TextUtils.isEmpty(gVar.f12933a)) {
                this.f33420i.setVisibility(0);
            } else {
                this.f33420i.setVisibility(8);
            }
            o oVar = jVar.f12940d;
            if (oVar != null) {
                String str = oVar.f12946a;
                if (!TextUtils.isEmpty(str)) {
                    this.f33422k.setVisibility(0);
                    this.f33422k.setText(str);
                } else {
                    this.f33422k.setVisibility(8);
                }
                String str2 = oVar.f12947b;
                if (!TextUtils.isEmpty(str2)) {
                    this.f33422k.setTextColor(Color.parseColor(str2));
                }
            }
            o oVar2 = jVar.f12941e;
            if (oVar2 != null) {
                String str3 = oVar2.f12946a;
                if (!TextUtils.isEmpty(str3)) {
                    this.f33418f.setVisibility(0);
                    this.f33421j.setVisibility(0);
                    this.f33421j.setTextColor(Color.parseColor(oVar2.f12947b));
                    this.f33421j.setText(str3);
                    aVar = this.f33423l.f12943g;
                    if (aVar == null && (dVar = aVar.f12912b) != null && !TextUtils.isEmpty(dVar.f12922a.f12946a)) {
                        c.h(this.f33419g, dVar);
                        Button button = this.f33419g;
                        View.OnClickListener onClickListener = (View.OnClickListener) hashMap.get(this.f33423l.f12943g);
                        if (button != null) {
                            button.setOnClickListener(onClickListener);
                        }
                        this.f33419g.setVisibility(0);
                    } else {
                        this.f33419g.setVisibility(8);
                    }
                    ImageView imageView = this.f33420i;
                    n nVar = this.f33393b;
                    imageView.setMaxHeight(nVar.a());
                    this.f33420i.setMaxWidth(nVar.b());
                    this.h.setOnClickListener(bVar);
                    this.f33416d.setDismissListener(bVar);
                    c.g(this.f33417e, this.f33423l.h);
                }
            }
            this.f33418f.setVisibility(8);
            this.f33421j.setVisibility(8);
            aVar = this.f33423l.f12943g;
            if (aVar == null) {
            }
            this.f33419g.setVisibility(8);
            ImageView imageView2 = this.f33420i;
            n nVar2 = this.f33393b;
            imageView2.setMaxHeight(nVar2.a());
            this.f33420i.setMaxWidth(nVar2.b());
            this.h.setOnClickListener(bVar);
            this.f33416d.setDismissListener(bVar);
            c.g(this.f33417e, this.f33423l.h);
        }
        return this.f33424m;
    }
}
