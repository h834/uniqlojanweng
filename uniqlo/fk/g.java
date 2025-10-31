package fk;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HeadingDisplayType.kt */
/* loaded from: classes2.dex */
public final class g {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;

    @NotNull
    public static final a Companion;
    public static final g Display1 = new g("Display1", 0, R.dimen.textsize_display_1);
    public static final g Display2 = new g("Display2", 1, R.dimen.textsize_display_1);
    public static final g Display3 = new g("Display3", 2, R.dimen.textsize_display_3);
    public static final g Display4 = new g("Display4", 3, R.dimen.textsize_display_4);
    public static final g Display5 = new g("Display5", 4, R.dimen.textsize_display_5);
    private final int textSize;

    /* compiled from: HeadingDisplayType.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static g a(String str) {
            if (str != null) {
                switch (str.hashCode()) {
                    case 285081519:
                        if (str.equals("display1")) {
                            return g.Display1;
                        }
                        break;
                    case 285081520:
                        if (str.equals("display2")) {
                            return g.Display2;
                        }
                        break;
                    case 285081521:
                        if (str.equals("display3")) {
                            return g.Display3;
                        }
                        break;
                    case 285081522:
                        if (str.equals("display4")) {
                            return g.Display4;
                        }
                        break;
                    case 285081523:
                        if (str.equals("display5")) {
                            return g.Display5;
                        }
                        break;
                }
            }
            return g.Display1;
        }
    }

    private static final /* synthetic */ g[] $values() {
        return new g[]{Display1, Display2, Display3, Display4, Display5};
    }

    static {
        g[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private g(String str, int i10, int i11) {
        this.textSize = i11;
    }

    @NotNull
    public static fs.a<g> getEntries() {
        return $ENTRIES;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }

    public final int getTextSize() {
        return this.textSize;
    }
}
