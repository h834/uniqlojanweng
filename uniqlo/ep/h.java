package ep;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.ja.catalogue.view.widget.LabeledTextTableView;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.cy;
import kotlin.jvm.functions.Function0;

/* compiled from: LabeledTextTableView.kt */
/* loaded from: classes2.dex */
public final class h extends ms.j implements Function0<cy> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f13351a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LabeledTextTableView f13352b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, LabeledTextTableView labeledTextTableView) {
        super(0);
        this.f13351a = context;
        this.f13352b = labeledTextTableView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final cy invoke() {
        LayoutInflater from = LayoutInflater.from(this.f13351a);
        int i10 = cy.D;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        return (cy) v.Y(from, R.layout.view_store_detail_time, this.f13352b, true, null);
    }
}
