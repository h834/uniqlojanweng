package ac;

import ag.x;
import android.R;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.appcompat.widget.h1;
import androidx.datastore.preferences.protobuf.h;
import androidx.fragment.app.h0;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.internal.p002firebaseauthapi.zzags;
import com.google.android.gms.internal.p002firebaseauthapi.zzahp;
import d2.q;
import fo.t0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import lh.m;
import pe.t;
import pe.w;
import q8.a1;
import yq.j;
import yq.k;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements j, m, of.c, k, yq.b {

    /* renamed from: b, reason: collision with root package name */
    public static a1 f451b;

    /* renamed from: a, reason: collision with root package name */
    public static final g f449a = new g();

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f453c = {R.attr.orientation};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f454d = {R.attr.background, R.attr.touchscreenBlocksFocus, R.attr.keyboardNavigationCluster, com.uniqlo.sg.catalogue.R.attr.elevation, com.uniqlo.sg.catalogue.R.attr.expanded, com.uniqlo.sg.catalogue.R.attr.liftOnScroll, com.uniqlo.sg.catalogue.R.attr.liftOnScrollColor, com.uniqlo.sg.catalogue.R.attr.liftOnScrollTargetViewId, com.uniqlo.sg.catalogue.R.attr.statusBarForeground};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f455e = {com.uniqlo.sg.catalogue.R.attr.layout_scrollEffect, com.uniqlo.sg.catalogue.R.attr.layout_scrollFlags, com.uniqlo.sg.catalogue.R.attr.layout_scrollInterpolator};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f456f = {com.uniqlo.sg.catalogue.R.attr.autoAdjustToWithinGrandparentBounds, com.uniqlo.sg.catalogue.R.attr.backgroundColor, com.uniqlo.sg.catalogue.R.attr.badgeGravity, com.uniqlo.sg.catalogue.R.attr.badgeHeight, com.uniqlo.sg.catalogue.R.attr.badgeRadius, com.uniqlo.sg.catalogue.R.attr.badgeShapeAppearance, com.uniqlo.sg.catalogue.R.attr.badgeShapeAppearanceOverlay, com.uniqlo.sg.catalogue.R.attr.badgeText, com.uniqlo.sg.catalogue.R.attr.badgeTextAppearance, com.uniqlo.sg.catalogue.R.attr.badgeTextColor, com.uniqlo.sg.catalogue.R.attr.badgeVerticalPadding, com.uniqlo.sg.catalogue.R.attr.badgeWidePadding, com.uniqlo.sg.catalogue.R.attr.badgeWidth, com.uniqlo.sg.catalogue.R.attr.badgeWithTextHeight, com.uniqlo.sg.catalogue.R.attr.badgeWithTextRadius, com.uniqlo.sg.catalogue.R.attr.badgeWithTextShapeAppearance, com.uniqlo.sg.catalogue.R.attr.badgeWithTextShapeAppearanceOverlay, com.uniqlo.sg.catalogue.R.attr.badgeWithTextWidth, com.uniqlo.sg.catalogue.R.attr.horizontalOffset, com.uniqlo.sg.catalogue.R.attr.horizontalOffsetWithText, com.uniqlo.sg.catalogue.R.attr.largeFontVerticalOffsetAdjustment, com.uniqlo.sg.catalogue.R.attr.maxCharacterCount, com.uniqlo.sg.catalogue.R.attr.maxNumber, com.uniqlo.sg.catalogue.R.attr.number, com.uniqlo.sg.catalogue.R.attr.offsetAlignmentMode, com.uniqlo.sg.catalogue.R.attr.verticalOffset, com.uniqlo.sg.catalogue.R.attr.verticalOffsetWithText};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f457i = {R.attr.maxWidth, R.attr.maxHeight, R.attr.elevation, com.uniqlo.sg.catalogue.R.attr.backgroundTint, com.uniqlo.sg.catalogue.R.attr.behavior_draggable, com.uniqlo.sg.catalogue.R.attr.behavior_expandedOffset, com.uniqlo.sg.catalogue.R.attr.behavior_fitToContents, com.uniqlo.sg.catalogue.R.attr.behavior_halfExpandedRatio, com.uniqlo.sg.catalogue.R.attr.behavior_hideable, com.uniqlo.sg.catalogue.R.attr.behavior_peekHeight, com.uniqlo.sg.catalogue.R.attr.behavior_saveFlags, com.uniqlo.sg.catalogue.R.attr.behavior_significantVelocityThreshold, com.uniqlo.sg.catalogue.R.attr.behavior_skipCollapsed, com.uniqlo.sg.catalogue.R.attr.gestureInsetBottomIgnored, com.uniqlo.sg.catalogue.R.attr.marginLeftSystemWindowInsets, com.uniqlo.sg.catalogue.R.attr.marginRightSystemWindowInsets, com.uniqlo.sg.catalogue.R.attr.marginTopSystemWindowInsets, com.uniqlo.sg.catalogue.R.attr.paddingBottomSystemWindowInsets, com.uniqlo.sg.catalogue.R.attr.paddingLeftSystemWindowInsets, com.uniqlo.sg.catalogue.R.attr.paddingRightSystemWindowInsets, com.uniqlo.sg.catalogue.R.attr.paddingTopSystemWindowInsets, com.uniqlo.sg.catalogue.R.attr.shapeAppearance, com.uniqlo.sg.catalogue.R.attr.shapeAppearanceOverlay, com.uniqlo.sg.catalogue.R.attr.shouldRemoveExpandedCorners};

    /* renamed from: p, reason: collision with root package name */
    public static final int[] f458p = {com.uniqlo.sg.catalogue.R.attr.carousel_alignment, com.uniqlo.sg.catalogue.R.attr.carousel_backwardTransition, com.uniqlo.sg.catalogue.R.attr.carousel_emptyViewsBehavior, com.uniqlo.sg.catalogue.R.attr.carousel_firstView, com.uniqlo.sg.catalogue.R.attr.carousel_forwardTransition, com.uniqlo.sg.catalogue.R.attr.carousel_infinite, com.uniqlo.sg.catalogue.R.attr.carousel_nextState, com.uniqlo.sg.catalogue.R.attr.carousel_previousState, com.uniqlo.sg.catalogue.R.attr.carousel_touchUpMode, com.uniqlo.sg.catalogue.R.attr.carousel_touchUp_dampeningFactor, com.uniqlo.sg.catalogue.R.attr.carousel_touchUp_velocityThreshold};

    /* renamed from: q, reason: collision with root package name */
    public static final int[] f459q = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.ellipsize, R.attr.maxWidth, R.attr.text, R.attr.checkable, com.uniqlo.sg.catalogue.R.attr.checkedIcon, com.uniqlo.sg.catalogue.R.attr.checkedIconEnabled, com.uniqlo.sg.catalogue.R.attr.checkedIconTint, com.uniqlo.sg.catalogue.R.attr.checkedIconVisible, com.uniqlo.sg.catalogue.R.attr.chipBackgroundColor, com.uniqlo.sg.catalogue.R.attr.chipCornerRadius, com.uniqlo.sg.catalogue.R.attr.chipEndPadding, com.uniqlo.sg.catalogue.R.attr.chipIcon, com.uniqlo.sg.catalogue.R.attr.chipIconEnabled, com.uniqlo.sg.catalogue.R.attr.chipIconSize, com.uniqlo.sg.catalogue.R.attr.chipIconTint, com.uniqlo.sg.catalogue.R.attr.chipIconVisible, com.uniqlo.sg.catalogue.R.attr.chipMinHeight, com.uniqlo.sg.catalogue.R.attr.chipMinTouchTargetSize, com.uniqlo.sg.catalogue.R.attr.chipStartPadding, com.uniqlo.sg.catalogue.R.attr.chipStrokeColor, com.uniqlo.sg.catalogue.R.attr.chipStrokeWidth, com.uniqlo.sg.catalogue.R.attr.chipSurfaceColor, com.uniqlo.sg.catalogue.R.attr.closeIcon, com.uniqlo.sg.catalogue.R.attr.closeIconEnabled, com.uniqlo.sg.catalogue.R.attr.closeIconEndPadding, com.uniqlo.sg.catalogue.R.attr.closeIconSize, com.uniqlo.sg.catalogue.R.attr.closeIconStartPadding, com.uniqlo.sg.catalogue.R.attr.closeIconTint, com.uniqlo.sg.catalogue.R.attr.closeIconVisible, com.uniqlo.sg.catalogue.R.attr.ensureMinTouchTargetSize, com.uniqlo.sg.catalogue.R.attr.hideMotionSpec, com.uniqlo.sg.catalogue.R.attr.iconEndPadding, com.uniqlo.sg.catalogue.R.attr.iconStartPadding, com.uniqlo.sg.catalogue.R.attr.rippleColor, com.uniqlo.sg.catalogue.R.attr.shapeAppearance, com.uniqlo.sg.catalogue.R.attr.shapeAppearanceOverlay, com.uniqlo.sg.catalogue.R.attr.showMotionSpec, com.uniqlo.sg.catalogue.R.attr.textEndPadding, com.uniqlo.sg.catalogue.R.attr.textStartPadding};

    /* renamed from: r, reason: collision with root package name */
    public static final int[] f460r = {com.uniqlo.sg.catalogue.R.attr.clockFaceBackgroundColor, com.uniqlo.sg.catalogue.R.attr.clockNumberTextColor};

    /* renamed from: s, reason: collision with root package name */
    public static final int[] f461s = {com.uniqlo.sg.catalogue.R.attr.clockHandColor, com.uniqlo.sg.catalogue.R.attr.materialCircleRadius, com.uniqlo.sg.catalogue.R.attr.selectorSize};

    /* renamed from: t, reason: collision with root package name */
    public static final int[] f462t = {com.uniqlo.sg.catalogue.R.attr.collapsedTitleGravity, com.uniqlo.sg.catalogue.R.attr.collapsedTitleTextAppearance, com.uniqlo.sg.catalogue.R.attr.collapsedTitleTextColor, com.uniqlo.sg.catalogue.R.attr.contentScrim, com.uniqlo.sg.catalogue.R.attr.expandedTitleGravity, com.uniqlo.sg.catalogue.R.attr.expandedTitleMargin, com.uniqlo.sg.catalogue.R.attr.expandedTitleMarginBottom, com.uniqlo.sg.catalogue.R.attr.expandedTitleMarginEnd, com.uniqlo.sg.catalogue.R.attr.expandedTitleMarginStart, com.uniqlo.sg.catalogue.R.attr.expandedTitleMarginTop, com.uniqlo.sg.catalogue.R.attr.expandedTitleTextAppearance, com.uniqlo.sg.catalogue.R.attr.expandedTitleTextColor, com.uniqlo.sg.catalogue.R.attr.extraMultilineHeightEnabled, com.uniqlo.sg.catalogue.R.attr.forceApplySystemWindowInsetTop, com.uniqlo.sg.catalogue.R.attr.maxLines, com.uniqlo.sg.catalogue.R.attr.scrimAnimationDuration, com.uniqlo.sg.catalogue.R.attr.scrimVisibleHeightTrigger, com.uniqlo.sg.catalogue.R.attr.statusBarScrim, com.uniqlo.sg.catalogue.R.attr.title, com.uniqlo.sg.catalogue.R.attr.titleCollapseMode, com.uniqlo.sg.catalogue.R.attr.titleEnabled, com.uniqlo.sg.catalogue.R.attr.titlePositionInterpolator, com.uniqlo.sg.catalogue.R.attr.titleTextEllipsize, com.uniqlo.sg.catalogue.R.attr.toolbarId};
    public static final int[] u = {com.uniqlo.sg.catalogue.R.attr.layout_collapseMode, com.uniqlo.sg.catalogue.R.attr.layout_collapseParallaxMultiplier};

    /* renamed from: v, reason: collision with root package name */
    public static final int[] f463v = {com.uniqlo.sg.catalogue.R.attr.behavior_autoHide, com.uniqlo.sg.catalogue.R.attr.behavior_autoShrink};

    /* renamed from: w, reason: collision with root package name */
    public static final int[] f464w = {R.attr.enabled, com.uniqlo.sg.catalogue.R.attr.backgroundTint, com.uniqlo.sg.catalogue.R.attr.backgroundTintMode, com.uniqlo.sg.catalogue.R.attr.borderWidth, com.uniqlo.sg.catalogue.R.attr.elevation, com.uniqlo.sg.catalogue.R.attr.ensureMinTouchTargetSize, com.uniqlo.sg.catalogue.R.attr.fabCustomSize, com.uniqlo.sg.catalogue.R.attr.fabSize, com.uniqlo.sg.catalogue.R.attr.hideMotionSpec, com.uniqlo.sg.catalogue.R.attr.hoveredFocusedTranslationZ, com.uniqlo.sg.catalogue.R.attr.maxImageSize, com.uniqlo.sg.catalogue.R.attr.pressedTranslationZ, com.uniqlo.sg.catalogue.R.attr.rippleColor, com.uniqlo.sg.catalogue.R.attr.shapeAppearance, com.uniqlo.sg.catalogue.R.attr.shapeAppearanceOverlay, com.uniqlo.sg.catalogue.R.attr.showMotionSpec, com.uniqlo.sg.catalogue.R.attr.useCompatPadding};

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f465x = {com.uniqlo.sg.catalogue.R.attr.behavior_autoHide};

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f466y = {R.attr.foreground, R.attr.foregroundGravity, com.uniqlo.sg.catalogue.R.attr.foregroundInsidePadding};

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f467z = {R.attr.inputType, R.attr.popupElevation, com.uniqlo.sg.catalogue.R.attr.dropDownBackgroundTint, com.uniqlo.sg.catalogue.R.attr.simpleItemLayout, com.uniqlo.sg.catalogue.R.attr.simpleItemSelectedColor, com.uniqlo.sg.catalogue.R.attr.simpleItemSelectedRippleColor, com.uniqlo.sg.catalogue.R.attr.simpleItems};
    public static final int[] A = {R.attr.background, R.attr.insetLeft, R.attr.insetRight, R.attr.insetTop, R.attr.insetBottom, R.attr.checkable, com.uniqlo.sg.catalogue.R.attr.backgroundTint, com.uniqlo.sg.catalogue.R.attr.backgroundTintMode, com.uniqlo.sg.catalogue.R.attr.cornerRadius, com.uniqlo.sg.catalogue.R.attr.elevation, com.uniqlo.sg.catalogue.R.attr.icon, com.uniqlo.sg.catalogue.R.attr.iconGravity, com.uniqlo.sg.catalogue.R.attr.iconPadding, com.uniqlo.sg.catalogue.R.attr.iconSize, com.uniqlo.sg.catalogue.R.attr.iconTint, com.uniqlo.sg.catalogue.R.attr.iconTintMode, com.uniqlo.sg.catalogue.R.attr.rippleColor, com.uniqlo.sg.catalogue.R.attr.shapeAppearance, com.uniqlo.sg.catalogue.R.attr.shapeAppearanceOverlay, com.uniqlo.sg.catalogue.R.attr.strokeColor, com.uniqlo.sg.catalogue.R.attr.strokeWidth, com.uniqlo.sg.catalogue.R.attr.toggleCheckedStateOnClick};
    public static final int[] B = {R.attr.enabled, com.uniqlo.sg.catalogue.R.attr.checkedButton, com.uniqlo.sg.catalogue.R.attr.selectionRequired, com.uniqlo.sg.catalogue.R.attr.singleSelection};
    public static final int[] C = {R.attr.windowFullscreen, com.uniqlo.sg.catalogue.R.attr.backgroundTint, com.uniqlo.sg.catalogue.R.attr.dayInvalidStyle, com.uniqlo.sg.catalogue.R.attr.daySelectedStyle, com.uniqlo.sg.catalogue.R.attr.dayStyle, com.uniqlo.sg.catalogue.R.attr.dayTodayStyle, com.uniqlo.sg.catalogue.R.attr.nestedScrollable, com.uniqlo.sg.catalogue.R.attr.rangeFillColor, com.uniqlo.sg.catalogue.R.attr.yearSelectedStyle, com.uniqlo.sg.catalogue.R.attr.yearStyle, com.uniqlo.sg.catalogue.R.attr.yearTodayStyle};
    public static final int[] D = {R.attr.insetLeft, R.attr.insetRight, R.attr.insetTop, R.attr.insetBottom, com.uniqlo.sg.catalogue.R.attr.itemFillColor, com.uniqlo.sg.catalogue.R.attr.itemShapeAppearance, com.uniqlo.sg.catalogue.R.attr.itemShapeAppearanceOverlay, com.uniqlo.sg.catalogue.R.attr.itemStrokeColor, com.uniqlo.sg.catalogue.R.attr.itemStrokeWidth, com.uniqlo.sg.catalogue.R.attr.itemTextColor};
    public static final int[] E = {R.attr.button, com.uniqlo.sg.catalogue.R.attr.buttonCompat, com.uniqlo.sg.catalogue.R.attr.buttonIcon, com.uniqlo.sg.catalogue.R.attr.buttonIconTint, com.uniqlo.sg.catalogue.R.attr.buttonIconTintMode, com.uniqlo.sg.catalogue.R.attr.buttonTint, com.uniqlo.sg.catalogue.R.attr.centerIfNoTextEnabled, com.uniqlo.sg.catalogue.R.attr.checkedState, com.uniqlo.sg.catalogue.R.attr.errorAccessibilityLabel, com.uniqlo.sg.catalogue.R.attr.errorShown, com.uniqlo.sg.catalogue.R.attr.useMaterialThemeColors};
    public static final int[] F = {com.uniqlo.sg.catalogue.R.attr.buttonTint, com.uniqlo.sg.catalogue.R.attr.useMaterialThemeColors};
    public static final int[] G = {com.uniqlo.sg.catalogue.R.attr.shapeAppearance, com.uniqlo.sg.catalogue.R.attr.shapeAppearanceOverlay};
    public static final int[] H = {R.attr.letterSpacing, R.attr.lineHeight, com.uniqlo.sg.catalogue.R.attr.lineHeight};
    public static final int[] I = {R.attr.textAppearance, R.attr.lineHeight, com.uniqlo.sg.catalogue.R.attr.lineHeight};
    public static final int[] J = {com.uniqlo.sg.catalogue.R.attr.logoAdjustViewBounds, com.uniqlo.sg.catalogue.R.attr.logoScaleType, com.uniqlo.sg.catalogue.R.attr.navigationIconTint, com.uniqlo.sg.catalogue.R.attr.subtitleCentered, com.uniqlo.sg.catalogue.R.attr.titleCentered};
    public static final int[] K = {com.uniqlo.sg.catalogue.R.attr.materialCircleRadius};
    public static final int[] L = {com.uniqlo.sg.catalogue.R.attr.behavior_overlapTop};
    public static final int[] M = {com.uniqlo.sg.catalogue.R.attr.cornerFamily, com.uniqlo.sg.catalogue.R.attr.cornerFamilyBottomLeft, com.uniqlo.sg.catalogue.R.attr.cornerFamilyBottomRight, com.uniqlo.sg.catalogue.R.attr.cornerFamilyTopLeft, com.uniqlo.sg.catalogue.R.attr.cornerFamilyTopRight, com.uniqlo.sg.catalogue.R.attr.cornerSize, com.uniqlo.sg.catalogue.R.attr.cornerSizeBottomLeft, com.uniqlo.sg.catalogue.R.attr.cornerSizeBottomRight, com.uniqlo.sg.catalogue.R.attr.cornerSizeTopLeft, com.uniqlo.sg.catalogue.R.attr.cornerSizeTopRight};
    public static final int[] N = {com.uniqlo.sg.catalogue.R.attr.contentPadding, com.uniqlo.sg.catalogue.R.attr.contentPaddingBottom, com.uniqlo.sg.catalogue.R.attr.contentPaddingEnd, com.uniqlo.sg.catalogue.R.attr.contentPaddingLeft, com.uniqlo.sg.catalogue.R.attr.contentPaddingRight, com.uniqlo.sg.catalogue.R.attr.contentPaddingStart, com.uniqlo.sg.catalogue.R.attr.contentPaddingTop, com.uniqlo.sg.catalogue.R.attr.shapeAppearance, com.uniqlo.sg.catalogue.R.attr.shapeAppearanceOverlay, com.uniqlo.sg.catalogue.R.attr.strokeColor, com.uniqlo.sg.catalogue.R.attr.strokeWidth};
    public static final int[] O = {R.attr.maxWidth, R.attr.maxHeight, R.attr.elevation, com.uniqlo.sg.catalogue.R.attr.backgroundTint, com.uniqlo.sg.catalogue.R.attr.behavior_draggable, com.uniqlo.sg.catalogue.R.attr.coplanarSiblingViewId, com.uniqlo.sg.catalogue.R.attr.shapeAppearance, com.uniqlo.sg.catalogue.R.attr.shapeAppearanceOverlay};
    public static final int[] P = {R.attr.maxWidth, com.uniqlo.sg.catalogue.R.attr.actionTextColorAlpha, com.uniqlo.sg.catalogue.R.attr.animationMode, com.uniqlo.sg.catalogue.R.attr.backgroundOverlayColorAlpha, com.uniqlo.sg.catalogue.R.attr.backgroundTint, com.uniqlo.sg.catalogue.R.attr.backgroundTintMode, com.uniqlo.sg.catalogue.R.attr.elevation, com.uniqlo.sg.catalogue.R.attr.maxActionInlineWidth, com.uniqlo.sg.catalogue.R.attr.shapeAppearance, com.uniqlo.sg.catalogue.R.attr.shapeAppearanceOverlay};
    public static final int[] Q = {com.uniqlo.sg.catalogue.R.attr.tabBackground, com.uniqlo.sg.catalogue.R.attr.tabContentStart, com.uniqlo.sg.catalogue.R.attr.tabGravity, com.uniqlo.sg.catalogue.R.attr.tabIconTint, com.uniqlo.sg.catalogue.R.attr.tabIconTintMode, com.uniqlo.sg.catalogue.R.attr.tabIndicator, com.uniqlo.sg.catalogue.R.attr.tabIndicatorAnimationDuration, com.uniqlo.sg.catalogue.R.attr.tabIndicatorAnimationMode, com.uniqlo.sg.catalogue.R.attr.tabIndicatorColor, com.uniqlo.sg.catalogue.R.attr.tabIndicatorFullWidth, com.uniqlo.sg.catalogue.R.attr.tabIndicatorGravity, com.uniqlo.sg.catalogue.R.attr.tabIndicatorHeight, com.uniqlo.sg.catalogue.R.attr.tabInlineLabel, com.uniqlo.sg.catalogue.R.attr.tabMaxWidth, com.uniqlo.sg.catalogue.R.attr.tabMinWidth, com.uniqlo.sg.catalogue.R.attr.tabMode, com.uniqlo.sg.catalogue.R.attr.tabPadding, com.uniqlo.sg.catalogue.R.attr.tabPaddingBottom, com.uniqlo.sg.catalogue.R.attr.tabPaddingEnd, com.uniqlo.sg.catalogue.R.attr.tabPaddingStart, com.uniqlo.sg.catalogue.R.attr.tabPaddingTop, com.uniqlo.sg.catalogue.R.attr.tabRippleColor, com.uniqlo.sg.catalogue.R.attr.tabSelectedTextAppearance, com.uniqlo.sg.catalogue.R.attr.tabSelectedTextColor, com.uniqlo.sg.catalogue.R.attr.tabTextAppearance, com.uniqlo.sg.catalogue.R.attr.tabTextColor, com.uniqlo.sg.catalogue.R.attr.tabUnboundedRipple};
    public static final int[] R = {R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, com.uniqlo.sg.catalogue.R.attr.fontFamily, com.uniqlo.sg.catalogue.R.attr.fontVariationSettings, com.uniqlo.sg.catalogue.R.attr.textAllCaps, com.uniqlo.sg.catalogue.R.attr.textLocale};
    public static final int[] S = {com.uniqlo.sg.catalogue.R.attr.textInputLayoutFocusedRectEnabled};
    public static final int[] T = {R.attr.enabled, R.attr.textColorHint, R.attr.maxWidth, R.attr.minWidth, R.attr.hint, R.attr.maxEms, R.attr.minEms, com.uniqlo.sg.catalogue.R.attr.boxBackgroundColor, com.uniqlo.sg.catalogue.R.attr.boxBackgroundMode, com.uniqlo.sg.catalogue.R.attr.boxCollapsedPaddingTop, com.uniqlo.sg.catalogue.R.attr.boxCornerRadiusBottomEnd, com.uniqlo.sg.catalogue.R.attr.boxCornerRadiusBottomStart, com.uniqlo.sg.catalogue.R.attr.boxCornerRadiusTopEnd, com.uniqlo.sg.catalogue.R.attr.boxCornerRadiusTopStart, com.uniqlo.sg.catalogue.R.attr.boxStrokeColor, com.uniqlo.sg.catalogue.R.attr.boxStrokeErrorColor, com.uniqlo.sg.catalogue.R.attr.boxStrokeWidth, com.uniqlo.sg.catalogue.R.attr.boxStrokeWidthFocused, com.uniqlo.sg.catalogue.R.attr.counterEnabled, com.uniqlo.sg.catalogue.R.attr.counterMaxLength, com.uniqlo.sg.catalogue.R.attr.counterOverflowTextAppearance, com.uniqlo.sg.catalogue.R.attr.counterOverflowTextColor, com.uniqlo.sg.catalogue.R.attr.counterTextAppearance, com.uniqlo.sg.catalogue.R.attr.counterTextColor, com.uniqlo.sg.catalogue.R.attr.cursorColor, com.uniqlo.sg.catalogue.R.attr.cursorErrorColor, com.uniqlo.sg.catalogue.R.attr.endIconCheckable, com.uniqlo.sg.catalogue.R.attr.endIconContentDescription, com.uniqlo.sg.catalogue.R.attr.endIconDrawable, com.uniqlo.sg.catalogue.R.attr.endIconMinSize, com.uniqlo.sg.catalogue.R.attr.endIconMode, com.uniqlo.sg.catalogue.R.attr.endIconScaleType, com.uniqlo.sg.catalogue.R.attr.endIconTint, com.uniqlo.sg.catalogue.R.attr.endIconTintMode, com.uniqlo.sg.catalogue.R.attr.errorAccessibilityLiveRegion, com.uniqlo.sg.catalogue.R.attr.errorContentDescription, com.uniqlo.sg.catalogue.R.attr.errorEnabled, com.uniqlo.sg.catalogue.R.attr.errorIconDrawable, com.uniqlo.sg.catalogue.R.attr.errorIconTint, com.uniqlo.sg.catalogue.R.attr.errorIconTintMode, com.uniqlo.sg.catalogue.R.attr.errorTextAppearance, com.uniqlo.sg.catalogue.R.attr.errorTextColor, com.uniqlo.sg.catalogue.R.attr.expandedHintEnabled, com.uniqlo.sg.catalogue.R.attr.helperText, com.uniqlo.sg.catalogue.R.attr.helperTextEnabled, com.uniqlo.sg.catalogue.R.attr.helperTextTextAppearance, com.uniqlo.sg.catalogue.R.attr.helperTextTextColor, com.uniqlo.sg.catalogue.R.attr.hintAnimationEnabled, com.uniqlo.sg.catalogue.R.attr.hintEnabled, com.uniqlo.sg.catalogue.R.attr.hintTextAppearance, com.uniqlo.sg.catalogue.R.attr.hintTextColor, com.uniqlo.sg.catalogue.R.attr.passwordToggleContentDescription, com.uniqlo.sg.catalogue.R.attr.passwordToggleDrawable, com.uniqlo.sg.catalogue.R.attr.passwordToggleEnabled, com.uniqlo.sg.catalogue.R.attr.passwordToggleTint, com.uniqlo.sg.catalogue.R.attr.passwordToggleTintMode, com.uniqlo.sg.catalogue.R.attr.placeholderText, com.uniqlo.sg.catalogue.R.attr.placeholderTextAppearance, com.uniqlo.sg.catalogue.R.attr.placeholderTextColor, com.uniqlo.sg.catalogue.R.attr.prefixText, com.uniqlo.sg.catalogue.R.attr.prefixTextAppearance, com.uniqlo.sg.catalogue.R.attr.prefixTextColor, com.uniqlo.sg.catalogue.R.attr.shapeAppearance, com.uniqlo.sg.catalogue.R.attr.shapeAppearanceOverlay, com.uniqlo.sg.catalogue.R.attr.startIconCheckable, com.uniqlo.sg.catalogue.R.attr.startIconContentDescription, com.uniqlo.sg.catalogue.R.attr.startIconDrawable, com.uniqlo.sg.catalogue.R.attr.startIconMinSize, com.uniqlo.sg.catalogue.R.attr.startIconScaleType, com.uniqlo.sg.catalogue.R.attr.startIconTint, com.uniqlo.sg.catalogue.R.attr.startIconTintMode, com.uniqlo.sg.catalogue.R.attr.suffixText, com.uniqlo.sg.catalogue.R.attr.suffixTextAppearance, com.uniqlo.sg.catalogue.R.attr.suffixTextColor};
    public static final int[] U = {R.attr.textAppearance, com.uniqlo.sg.catalogue.R.attr.enforceMaterialTheme, com.uniqlo.sg.catalogue.R.attr.enforceTextAppearance};
    public static final int[] V = {com.uniqlo.sg.catalogue.R.attr.chipSize, com.uniqlo.sg.catalogue.R.attr.circleCrop, com.uniqlo.sg.catalogue.R.attr.maxSize};
    public static final int[] W = {com.uniqlo.sg.catalogue.R.attr.dotsClickable, com.uniqlo.sg.catalogue.R.attr.dotsColor, com.uniqlo.sg.catalogue.R.attr.dotsCornerRadius, com.uniqlo.sg.catalogue.R.attr.dotsElevation, com.uniqlo.sg.catalogue.R.attr.dotsSize, com.uniqlo.sg.catalogue.R.attr.dotsSpacing, com.uniqlo.sg.catalogue.R.attr.dotsWidthFactor, com.uniqlo.sg.catalogue.R.attr.progressMode, com.uniqlo.sg.catalogue.R.attr.selectedDotColor};
    public static final int[] X = {com.uniqlo.sg.catalogue.R.attr.extendTouchArea, com.uniqlo.sg.catalogue.R.attr.favorite};
    public static final int[] Y = {com.uniqlo.sg.catalogue.R.attr.dualPriceStyle, com.uniqlo.sg.catalogue.R.attr.priceStyle};
    public static final int[] Z = {com.uniqlo.sg.catalogue.R.attr.dampingRatio, com.uniqlo.sg.catalogue.R.attr.dotsClickable, com.uniqlo.sg.catalogue.R.attr.dotsColor, com.uniqlo.sg.catalogue.R.attr.dotsCornerRadius, com.uniqlo.sg.catalogue.R.attr.dotsSize, com.uniqlo.sg.catalogue.R.attr.dotsSpacing, com.uniqlo.sg.catalogue.R.attr.dotsStrokeColor, com.uniqlo.sg.catalogue.R.attr.dotsStrokeWidth, com.uniqlo.sg.catalogue.R.attr.stiffness};

    /* renamed from: a0, reason: collision with root package name */
    public static final g f450a0 = new g();

    /* renamed from: b0, reason: collision with root package name */
    public static final int[] f452b0 = {com.uniqlo.sg.catalogue.R.attr.swipeRefreshLayoutProgressSpinnerBackgroundColor};

    public static int A(float f10) {
        float f11;
        if (f10 < 0.0f) {
            f11 = -0.5f;
        } else {
            f11 = 0.5f;
        }
        return (int) (f10 + f11);
    }

    public static void B(t0 fragment, String message) {
        h0 h0Var;
        androidx.fragment.app.a1 a1Var;
        boolean z10;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Bundle bundle = new Bundle();
        Object obj = null;
        if (fragment == null || (h0Var = fragment.t()) == null) {
            h0Var = null;
        }
        if (h0Var != null) {
            if (fragment != null) {
                a1Var = fragment.A();
            } else {
                a1Var = null;
            }
            if (a1Var != null) {
                bundle.putInt("title", com.uniqlo.sg.catalogue.R.string.text_app_error_excessive_access_dialog_title);
                if (message.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    message = fragment.g0().getString(com.uniqlo.sg.catalogue.R.string.text_app_error_excessive_access_dialog_description);
                    Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                }
                Intrinsics.checkNotNullParameter(message, "message");
                bundle.putString("message_string", message);
                h0Var.c0("positive_listener", a1Var, new a1.d(obj, 7));
                bundle.putInt("positive_label", com.uniqlo.sg.catalogue.R.string.text_ok);
                e9.a aVar = new e9.a();
                aVar.k0(bundle);
                aVar.z0(fragment.t(), "");
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new IllegalStateException("Required value was null.");
    }

    public static int C(int i10) {
        return (int) (Integer.rotateLeft((int) (i10 * (-862048943)), 15) * 461845907);
    }

    public static int D(Object obj) {
        int hashCode;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return C(hashCode);
    }

    public static int E(int[] iArr) {
        int i10 = 0;
        for (int i11 : iArr) {
            i10 += i11;
        }
        return i10;
    }

    public static void F() {
        if (Looper.getMainLooper() == Looper.myLooper()) {
        } else {
            throw new IllegalStateException("Must be called from the main thread.");
        }
    }

    public static ArrayList G(List list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                pe.k H2 = H((zzags) it.next());
                if (H2 != null) {
                    arrayList.add(H2);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static pe.k H(zzags zzagsVar) {
        if (zzagsVar == null) {
            return null;
        }
        if (!TextUtils.isEmpty(zzagsVar.zze())) {
            String zzd = zzagsVar.zzd();
            String zzc = zzagsVar.zzc();
            long zza = zzagsVar.zza();
            String zze = zzagsVar.zze();
            r.f(zze);
            return new t(zza, zzd, zzc, zze);
        }
        if (zzagsVar.zzb() == null) {
            return null;
        }
        String zzd2 = zzagsVar.zzd();
        String zzc2 = zzagsVar.zzc();
        long zza2 = zzagsVar.zza();
        zzahp zzb = zzagsVar.zzb();
        r.k(zzb, "totpInfo cannot be null.");
        return new w(zzd2, zzc2, zza2, zzb);
    }

    public static final ExecutorService a(boolean z10) {
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new g5.c(z10));
        Intrinsics.checkNotNullExpressionValue(newFixedThreadPool, "newFixedThreadPool(\n    …)),\n        factory\n    )");
        return newFixedThreadPool;
    }

    public static void b(String str, boolean z10) {
        if (z10) {
        } else {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static void c(boolean z10) {
        if (z10) {
        } else {
            throw new IllegalArgumentException();
        }
    }

    public static void d(int i10, Object[] objArr) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (objArr[i11] == null) {
                throw new NullPointerException(x.f("at index ", i11));
            }
        }
    }

    public static void e(int i10, int i11) {
        if (i10 >= 0 && i10 < i11) {
        } else {
            throw new IndexOutOfBoundsException();
        }
    }

    public static void f(Object obj) {
        if (obj != null) {
        } else {
            throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }

    public static void g(String str, dagger.android.a aVar, Class cls) {
        if (aVar == null) {
            if (str.contains("%s")) {
                if (str.indexOf("%s") == str.lastIndexOf("%s")) {
                    throw new NullPointerException(str.replace("%s", cls.getCanonicalName()));
                }
                throw new IllegalArgumentException("errorMessageTemplate has more than one format specifier");
            }
            throw new IllegalArgumentException("errorMessageTemplate has no format specifiers");
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
        } else {
            throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }

    public static void i(boolean z10) {
        if (z10) {
        } else {
            throw new IllegalStateException();
        }
    }

    public static void j(Object obj) {
        if (obj != null) {
        } else {
            throw new IllegalStateException();
        }
    }

    public static void k(Object obj, String str) {
        if (obj != null) {
        } else {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static int l(up.b bVar, long j10, long j11) {
        bVar.h(8, 16);
        ByteBuffer byteBuffer = bVar.f32770a;
        int i10 = bVar.f32771b - 8;
        bVar.f32771b = i10;
        byteBuffer.putLong(i10, j11);
        for (int i11 = 0; i11 < 4; i11++) {
            ByteBuffer byteBuffer2 = bVar.f32770a;
            int i12 = bVar.f32771b - 1;
            bVar.f32771b = i12;
            byteBuffer2.put(i12, (byte) 0);
        }
        ByteBuffer byteBuffer3 = bVar.f32770a;
        int i13 = bVar.f32771b - 4;
        bVar.f32771b = i13;
        byteBuffer3.putInt(i13, (int) j10);
        return bVar.g();
    }

    public static String m(h hVar) {
        StringBuilder sb2 = new StringBuilder(hVar.size());
        for (int i10 = 0; i10 < hVar.size(); i10++) {
            byte a10 = hVar.a(i10);
            if (a10 != 34) {
                if (a10 != 39) {
                    if (a10 != 92) {
                        switch (a10) {
                            case 7:
                                sb2.append("\\a");
                                break;
                            case 8:
                                sb2.append("\\b");
                                break;
                            case 9:
                                sb2.append("\\t");
                                break;
                            case 10:
                                sb2.append("\\n");
                                break;
                            case 11:
                                sb2.append("\\v");
                                break;
                            case 12:
                                sb2.append("\\f");
                                break;
                            case 13:
                                sb2.append("\\r");
                                break;
                            default:
                                if (a10 >= 32 && a10 <= 126) {
                                    sb2.append((char) a10);
                                    break;
                                } else {
                                    sb2.append('\\');
                                    sb2.append((char) (((a10 >>> 6) & 3) + 48));
                                    sb2.append((char) (((a10 >>> 3) & 7) + 48));
                                    sb2.append((char) ((a10 & 7) + 48));
                                    break;
                                }
                                break;
                        }
                    } else {
                        sb2.append("\\\\");
                    }
                } else {
                    sb2.append("\\'");
                }
            } else {
                sb2.append("\\\"");
            }
        }
        return sb2.toString();
    }

    public static String n(com.google.protobuf.g gVar) {
        StringBuilder sb2 = new StringBuilder(gVar.size());
        for (int i10 = 0; i10 < gVar.size(); i10++) {
            byte a10 = gVar.a(i10);
            if (a10 != 34) {
                if (a10 != 39) {
                    if (a10 != 92) {
                        switch (a10) {
                            case 7:
                                sb2.append("\\a");
                                break;
                            case 8:
                                sb2.append("\\b");
                                break;
                            case 9:
                                sb2.append("\\t");
                                break;
                            case 10:
                                sb2.append("\\n");
                                break;
                            case 11:
                                sb2.append("\\v");
                                break;
                            case 12:
                                sb2.append("\\f");
                                break;
                            case 13:
                                sb2.append("\\r");
                                break;
                            default:
                                if (a10 >= 32 && a10 <= 126) {
                                    sb2.append((char) a10);
                                    break;
                                } else {
                                    sb2.append('\\');
                                    sb2.append((char) (((a10 >>> 6) & 3) + 48));
                                    sb2.append((char) (((a10 >>> 3) & 7) + 48));
                                    sb2.append((char) ((a10 & 7) + 48));
                                    break;
                                }
                                break;
                        }
                    } else {
                        sb2.append("\\\\");
                    }
                } else {
                    sb2.append("\\'");
                }
            } else {
                sb2.append("\\\"");
            }
        }
        return sb2.toString();
    }

    public static int o(float[] fArr, int[] iArr, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        int i10 = a.e.API_PRIORITY_OTHER;
        for (int i11 = 0; i11 < 6; i11++) {
            int ceil = (int) Math.ceil(fArr[i11]);
            iArr[i11] = ceil;
            if (i10 > ceil) {
                Arrays.fill(bArr, (byte) 0);
                i10 = ceil;
            }
            if (i10 == ceil) {
                bArr[i11] = (byte) (bArr[i11] + 1);
            }
        }
        return i10;
    }

    public static String p(String str, String str2) {
        return String.format("%s/project/%s/performance/app/android:%s", "https://console.firebase.google.com", str, str2);
    }

    public static int q(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static void r(char c10) {
        String hexString = Integer.toHexString(c10);
        throw new IllegalArgumentException("Illegal character: " + c10 + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    public static boolean s(char c10) {
        if (c10 >= 128 && c10 <= 255) {
            return true;
        }
        return false;
    }

    public static boolean t(char c10) {
        boolean z10;
        if (c10 != '\r' && c10 != '*' && c10 != '>') {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 && c10 != ' ' && ((c10 < '0' || c10 > '9') && (c10 < 'A' || c10 > 'Z'))) {
            return false;
        }
        return true;
    }

    public static String u(String str, Object... objArr) {
        int indexOf;
        String sb2;
        String valueOf = String.valueOf(str);
        int i10 = 0;
        for (int i11 = 0; i11 < objArr.length; i11++) {
            Object obj = objArr[i11];
            if (obj == null) {
                sb2 = "null";
            } else {
                try {
                    sb2 = obj.toString();
                } catch (Exception e10) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str2, (Throwable) e10);
                    StringBuilder o10 = a0.f.o("<", str2, " threw ");
                    o10.append(e10.getClass().getName());
                    o10.append(">");
                    sb2 = o10.toString();
                }
            }
            objArr[i11] = sb2;
        }
        StringBuilder sb3 = new StringBuilder((objArr.length * 16) + valueOf.length());
        int i12 = 0;
        while (i10 < objArr.length && (indexOf = valueOf.indexOf("%s", i12)) != -1) {
            sb3.append((CharSequence) valueOf, i12, indexOf);
            sb3.append(objArr[i10]);
            i12 = indexOf + 2;
            i10++;
        }
        sb3.append((CharSequence) valueOf, i12, valueOf.length());
        if (i10 < objArr.length) {
            sb3.append(" [");
            sb3.append(objArr[i10]);
            for (int i13 = i10 + 1; i13 < objArr.length; i13++) {
                sb3.append(", ");
                sb3.append(objArr[i13]);
            }
            sb3.append(']');
        }
        return sb3.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x01ef, code lost:
    
        return 5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int v(String str, int i10, int i11) {
        float[] fArr;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i12;
        boolean z14;
        if (i10 >= str.length()) {
            return i11;
        }
        if (i11 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[]{1.0f, 2.0f, 2.0f, 2.0f, 2.0f, 2.25f};
            fArr[i11] = 0.0f;
        }
        int i13 = 0;
        while (true) {
            int i14 = i10 + i13;
            if (i14 == str.length()) {
                byte[] bArr = new byte[6];
                int[] iArr = new int[6];
                int o10 = o(fArr, iArr, bArr);
                int i15 = 0;
                for (int i16 = 0; i16 < 6; i16++) {
                    i15 += bArr[i16];
                }
                if (iArr[0] == o10) {
                    return 0;
                }
                if (i15 == 1 && bArr[5] > 0) {
                    return 5;
                }
                if (i15 == 1 && bArr[4] > 0) {
                    return 4;
                }
                if (i15 == 1 && bArr[2] > 0) {
                    return 2;
                }
                if (i15 != 1 || bArr[3] <= 0) {
                    return 1;
                }
                return 3;
            }
            char charAt = str.charAt(i14);
            i13++;
            if (charAt >= '0' && charAt <= '9') {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                fArr[0] = fArr[0] + 0.5f;
            } else if (s(charAt)) {
                float ceil = (float) Math.ceil(fArr[0]);
                fArr[0] = ceil;
                fArr[0] = ceil + 2.0f;
            } else {
                float ceil2 = (float) Math.ceil(fArr[0]);
                fArr[0] = ceil2;
                fArr[0] = ceil2 + 1.0f;
            }
            if (charAt != ' ' && ((charAt < '0' || charAt > '9') && (charAt < 'A' || charAt > 'Z'))) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                fArr[1] = fArr[1] + 0.6666667f;
            } else if (s(charAt)) {
                fArr[1] = fArr[1] + 2.6666667f;
            } else {
                fArr[1] = fArr[1] + 1.3333334f;
            }
            if (charAt != ' ' && ((charAt < '0' || charAt > '9') && (charAt < 'a' || charAt > 'z'))) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (z12) {
                fArr[2] = fArr[2] + 0.6666667f;
            } else if (s(charAt)) {
                fArr[2] = fArr[2] + 2.6666667f;
            } else {
                fArr[2] = fArr[2] + 1.3333334f;
            }
            if (t(charAt)) {
                fArr[3] = fArr[3] + 0.6666667f;
            } else if (s(charAt)) {
                fArr[3] = fArr[3] + 4.3333335f;
            } else {
                fArr[3] = fArr[3] + 3.3333333f;
            }
            if (charAt >= ' ' && charAt <= '^') {
                z13 = true;
            } else {
                z13 = false;
            }
            if (z13) {
                i12 = 4;
                fArr[4] = fArr[4] + 0.75f;
            } else {
                i12 = 4;
                if (s(charAt)) {
                    fArr[4] = fArr[4] + 4.25f;
                } else {
                    fArr[4] = fArr[4] + 3.25f;
                }
            }
            fArr[5] = fArr[5] + 1.0f;
            if (i13 >= i12) {
                int[] iArr2 = new int[6];
                byte[] bArr2 = new byte[6];
                o(fArr, iArr2, bArr2);
                int i17 = 0;
                for (int i18 = 0; i18 < 6; i18++) {
                    i17 += bArr2[i18];
                }
                int i19 = iArr2[0];
                int i20 = iArr2[5];
                if (i19 < i20 && i19 < iArr2[1] && i19 < iArr2[2] && i19 < iArr2[3] && i19 < iArr2[4]) {
                    return 0;
                }
                if (i20 < i19) {
                    break;
                }
                byte b9 = bArr2[1];
                byte b10 = bArr2[2];
                byte b11 = bArr2[3];
                byte b12 = bArr2[4];
                if (b9 + b10 + b11 + b12 == 0) {
                    break;
                }
                if (i17 == 1 && b12 > 0) {
                    return 4;
                }
                if (i17 == 1 && b10 > 0) {
                    return 2;
                }
                if (i17 == 1 && b11 > 0) {
                    return 3;
                }
                int i21 = iArr2[1];
                int i22 = i21 + 1;
                if (i22 < i19 && i22 < i20 && i22 < iArr2[4] && i22 < iArr2[2]) {
                    int i23 = iArr2[3];
                    if (i21 < i23) {
                        return 1;
                    }
                    if (i21 == i23) {
                        for (int i24 = i10 + i13 + 1; i24 < str.length(); i24++) {
                            char charAt2 = str.charAt(i24);
                            if (charAt2 != '\r' && charAt2 != '*' && charAt2 != '>') {
                                z14 = false;
                            } else {
                                z14 = true;
                            }
                            if (z14) {
                                return 3;
                            }
                            if (!t(charAt2)) {
                                break;
                            }
                        }
                        return 1;
                    }
                }
            }
        }
    }

    public static void x(View view, EditorInfo editorInfo, InputConnection inputConnection) {
        if (inputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                if (parent instanceof h1) {
                    editorInfo.hintText = ((h1) parent).a();
                    return;
                }
            }
        }
    }

    public static long y(int i10, int i11, q qVar) {
        boolean z10;
        boolean z11;
        qVar.G(i10);
        if (qVar.f11345c - qVar.f11344b < 5) {
            return -9223372036854775807L;
        }
        int f10 = qVar.f();
        if ((8388608 & f10) != 0 || ((2096896 & f10) >> 8) != i11) {
            return -9223372036854775807L;
        }
        if ((f10 & 32) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && qVar.v() >= 7 && qVar.f11345c - qVar.f11344b >= 7) {
            if ((qVar.v() & 16) == 16) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                qVar.d(new byte[6], 0, 6);
                return ((r1[3] & 255) << 1) | ((r1[0] & 255) << 25) | ((r1[1] & 255) << 17) | ((r1[2] & 255) << 9) | ((r1[4] & 255) >> 7);
            }
        }
        return -9223372036854775807L;
    }

    public static void z(Set set, xp.a aVar) {
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                xp.a aVar2 = (xp.a) it.next();
                if (aVar2.equals(aVar)) {
                    set.remove(aVar2);
                } else if (aVar2 instanceof xp.e) {
                    xp.a aVar3 = aVar2;
                    while (aVar3 instanceof xp.e) {
                        aVar3 = ((xp.e) aVar3).a();
                    }
                    if (aVar3 == null || aVar3.equals(aVar)) {
                        set.remove(aVar2);
                    }
                }
            }
        }
    }

    @Override // yq.b
    public Object apply(Object t7, Object u10) {
        Intrinsics.checkNotNullExpressionValue(t7, "t");
        Intrinsics.checkNotNullExpressionValue(u10, "u");
        Integer num = (Integer) u10;
        Intrinsics.c(num);
        return (String) ((List) t7).get(num.intValue());
    }

    @Override // yq.k
    public boolean test(Object obj) {
        jm.b it = (jm.b) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.f20431b.isEmpty();
    }

    @Override // lh.m
    public Object w() {
        return new TreeSet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public Object apply(Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return (bk.a) it.f21785b;
    }
}
