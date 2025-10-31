package vf;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.firebase.inappmessaging.display.internal.layout.FiamCardView;
import com.google.firebase.inappmessaging.model.MessageType;
import com.uniqlo.sg.catalogue.R;
import eg.o;
import java.util.HashMap;
import uf.n;

/* compiled from: CardBindingWrapper.java */
/* loaded from: classes2.dex */
public final class d extends c {

    /* renamed from: d, reason: collision with root package name */
    public FiamCardView f33395d;

    /* renamed from: e, reason: collision with root package name */
    public yf.a f33396e;

    /* renamed from: f, reason: collision with root package name */
    public ScrollView f33397f;

    /* renamed from: g, reason: collision with root package name */
    public Button f33398g;
    public Button h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f33399i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f33400j;

    /* renamed from: k, reason: collision with root package name */
    public TextView f33401k;

    /* renamed from: l, reason: collision with root package name */
    public eg.f f33402l;

    /* renamed from: m, reason: collision with root package name */
    public View.OnClickListener f33403m;

    /* renamed from: n, reason: collision with root package name */
    public final a f33404n;

    /* compiled from: CardBindingWrapper.java */
    /* loaded from: classes2.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            d.this.f33399i.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    public d(n nVar, LayoutInflater layoutInflater, eg.i iVar) {
        super(nVar, layoutInflater, iVar);
        this.f33404n = new a();
    }

    @Override // vf.c
    @NonNull
    public final n a() {
        return this.f33393b;
    }

    @Override // vf.c
    @NonNull
    public final View b() {
        return this.f33396e;
    }

    @Override // vf.c
    @NonNull
    public final View.OnClickListener c() {
        return this.f33403m;
    }

    @Override // vf.c
    @NonNull
    public final ImageView d() {
        return this.f33399i;
    }

    @Override // vf.c
    @NonNull
    public final ViewGroup e() {
        return this.f33395d;
    }

    @Override // vf.c
    @NonNull
    public final ViewTreeObserver.OnGlobalLayoutListener f(HashMap hashMap, sf.b bVar) {
        eg.d dVar;
        String str;
        View inflate = this.f33394c.inflate(R.layout.card, (ViewGroup) null);
        this.f33397f = (ScrollView) inflate.findViewById(R.id.body_scroll);
        this.f33398g = (Button) inflate.findViewById(R.id.primary_button);
        this.h = (Button) inflate.findViewById(R.id.secondary_button);
        this.f33399i = (ImageView) inflate.findViewById(R.id.image_view);
        this.f33400j = (TextView) inflate.findViewById(R.id.message_body);
        this.f33401k = (TextView) inflate.findViewById(R.id.message_title);
        this.f33395d = (FiamCardView) inflate.findViewById(R.id.card_root);
        this.f33396e = (yf.a) inflate.findViewById(R.id.card_content_root);
        eg.i iVar = this.f33392a;
        if (iVar.f12937a.equals(MessageType.CARD)) {
            eg.f fVar = (eg.f) iVar;
            this.f33402l = fVar;
            this.f33401k.setText(fVar.f12927d.f12946a);
            this.f33401k.setTextColor(Color.parseColor(fVar.f12927d.f12947b));
            o oVar = fVar.f12928e;
            if (oVar != null && (str = oVar.f12946a) != null) {
                this.f33397f.setVisibility(0);
                this.f33400j.setVisibility(0);
                this.f33400j.setText(str);
                this.f33400j.setTextColor(Color.parseColor(oVar.f12947b));
            } else {
                this.f33397f.setVisibility(8);
                this.f33400j.setVisibility(8);
            }
            eg.f fVar2 = this.f33402l;
            if (fVar2.f12931i == null && fVar2.f12932j == null) {
                this.f33399i.setVisibility(8);
            } else {
                this.f33399i.setVisibility(0);
            }
            eg.f fVar3 = this.f33402l;
            eg.a aVar = fVar3.f12930g;
            c.h(this.f33398g, aVar.f12912b);
            Button button = this.f33398g;
            View.OnClickListener onClickListener = (View.OnClickListener) hashMap.get(aVar);
            if (button != null) {
                button.setOnClickListener(onClickListener);
            }
            this.f33398g.setVisibility(0);
            eg.a aVar2 = fVar3.h;
            if (aVar2 != null && (dVar = aVar2.f12912b) != null) {
                c.h(this.h, dVar);
                Button button2 = this.h;
                View.OnClickListener onClickListener2 = (View.OnClickListener) hashMap.get(aVar2);
                if (button2 != null) {
                    button2.setOnClickListener(onClickListener2);
                }
                this.h.setVisibility(0);
            } else {
                this.h.setVisibility(8);
            }
            ImageView imageView = this.f33399i;
            n nVar = this.f33393b;
            imageView.setMaxHeight(nVar.a());
            this.f33399i.setMaxWidth(nVar.b());
            this.f33403m = bVar;
            this.f33395d.setDismissListener(bVar);
            c.g(this.f33396e, this.f33402l.f12929f);
        }
        return this.f33404n;
    }
}
