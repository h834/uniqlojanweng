package ij;

import android.view.View;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.LabeledTextTableView;
import java.util.List;
import kotlin.Pair;

/* compiled from: CellStoreDetailTimeBinding.java */
/* loaded from: classes2.dex */
public abstract class bg extends h1.v {

    @NonNull
    public final LabeledTextTableView C;
    public List<Pair<String, String>> D;

    public bg(Object obj, View view, LabeledTextTableView labeledTextTableView) {
        super(0, view, obj);
        this.C = labeledTextTableView;
    }

    public abstract void n0(List<Pair<String, String>> list);
}
