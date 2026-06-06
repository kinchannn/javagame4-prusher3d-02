/**
 * 木
 */
public class PRSpriteGroupTree extends PRSpriteGroup implements PRConstant {

	/** X補正位置 */
	private		double		xHosei		= 0.0;

	/** 配置パターン */
	private		String		strPattern	= null;

	/**
	 * コンストラクタ
	 * @param application PRApplication
	 * @param strParam 配置パターン
	 */
	public PRSpriteGroupTree(PRApplication application, String strParam){
		super(application);
		this.strPattern = strParam;
	}

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * <pre>
	 */
	public void run(){

		// X補正位置移動
		xHosei = xHosei - application.getPRSpritePrusher().mx;

		// 一定時間経過の場合、
		if((time % 30) == 0){

			// スプライトを生成
			PRSpriteTree spriteTree = new PRSpriteTree(super.getPRApplication(), strPattern, xHosei, time / 15);

			// スプライトを追加
			super.getPRApplication().addNode(spriteTree);

		} // end if 一定時間経過の場合

		// ５秒経ったら、
		if(time > 300){
			// スプライトグループを消す
			super.getPRApplication().removeSpriteGroup(this);
		}

	} // end run

}
