<template>
	<div>
		<div class="center_view">
			<div class="list_search_view">
				<el-form :model="searchQuery" class="search_form" >
					<div class="search_view">
						<div class="search_label">
							药品名称：
						</div>
						<div class="search_box">
							<el-input class="search_inp" v-model="searchQuery.yaopinmingcheng" placeholder="药品名称"
								clearable>
							</el-input>
						</div>
					</div>
					<div class="search_btn_view">
						<el-button class="search_btn" type="primary" @click="searchClick()" size="small">搜索</el-button>
					</div>
				</el-form>
				<div class="btn_view">
					<el-button class="add_btn" type="success" @click="addClick" v-if="btnAuth('yaopinxinxi','新增')">
						<i class="iconfont icon-xinzeng1"></i>
						新增
					</el-button>
					<el-button class="del_btn" type="danger" :disabled="selRows.length?false:true" @click="delClick(null)"  v-if="btnAuth('yaopinxinxi','删除')">
						<i class="iconfont icon-shanchu4"></i>
						删除
					</el-button>
                    <el-button class="statis_btn" type="warning" @click="echartClick1" v-if="btnAuth('yaopinxinxi','药品库存统计')">
                        <i class="iconfont icon-bar-chart--line"></i>
                        药品库存统计
                    </el-button>
                    <el-button class="statis_btn" type="info" @click="checkStockAlertHandler" v-if="btnAuth('yaopinxinxi','库存预警检查')">
                        <i class="iconfont icon-tishi"></i>
                        库存预警检查
                    </el-button>
                    <el-button class="statis_btn" type="primary" @click="generatePurchaseSuggestionsHandler" v-if="btnAuth('yaopinxinxi','采购建议')">
                        <i class="iconfont icon-dingdan3"></i>
                        生成采购建议
                    </el-button>
				</div>
			</div>
			<el-table
				v-loading="listLoading"
				border
				:stripe='false'
				@selection-change="handleSelectionChange"
				ref="table"
				v-if="btnAuth('yaopinxinxi','查看')"
				:data="list"
				@row-click="listChange">
				<el-table-column :resizable='true' align="left" header-align="left" type="selection" width="55" />
				<el-table-column label="序号" width="70" :resizable='true' align="left" header-align="left">
					<template #default="scope">{{ (listQuery.page-1)*listQuery.limit+scope.$index + 1}}</template>
				</el-table-column>
				<el-table-column min-width="140"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="yaopinmingcheng"
					label="药品名称">
					<template #default="scope">
						{{scope.row.yaopinmingcheng}}
					</template>
				</el-table-column>
				<el-table-column min-width="140"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="guige"
					label="规格">
					<template #default="scope">
						{{scope.row.guige}}
					</template>
				</el-table-column>
				<el-table-column min-width="140"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="shengchanriqi"
					label="生产日期">
					<template #default="scope">
						{{scope.row.shengchanriqi}}
					</template>
				</el-table-column>
				<el-table-column min-width="140"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="youxiaoqi"
					label="有效期">
					<template #default="scope">
						{{scope.row.youxiaoqi}}
					</template>
				</el-table-column>
				<el-table-column min-width="140"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="danjia"
					label="单价">
					<template #default="scope">
						{{scope.row.danjia}}
					</template>
				</el-table-column>
				<el-table-column min-width="140"
				:resizable='true'
				:sortable='true'
				align="left"
				header-align="left"
				prop="kucun"
				label="库存">
				<template #default="scope">
					<el-tag :type="scope.row.kucun < scope.row.lowStockThreshold ? 'danger' : 'success'" size="small">
						{{scope.row.kucun}}
					</el-tag>
				</template>
			</el-table-column>
			<el-table-column min-width="140"
				:resizable='true'
				:sortable='true'
				align="left"
				header-align="left"
				prop="lowStockThreshold"
				label="最低库存阈值">
				<template #default="scope">
					{{scope.row.lowStockThreshold || '-'}}
				</template>
			</el-table-column>
				<el-table-column min-width="140"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="xinzengshijian"
					label="新增时间">
					<template #default="scope">
						{{scope.row.xinzengshijian}}
					</template>
				</el-table-column>
				<el-table-column min-width="140"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="beizhu"
					label="备注">
					<template #default="scope">
						{{scope.row.beizhu}}
					</template>
				</el-table-column>
				<el-table-column label="操作" width="300" :resizable='true' :sortable='true' align="left" header-align="left">
					<template #default="scope">
						<el-button class="view_btn" type="info" v-if=" btnAuth('yaopinxinxi','查看')" @click="infoClick(scope.row.id)">
							<i class="iconfont icon-sousuo2"></i>
							查看
						</el-button>
						<el-button class="edit_btn" type="primary" @click="editClick(scope.row.id)" v-if=" btnAuth('yaopinxinxi','修改')">
							<i class="iconfont icon-xiugai5"></i>
							修改						</el-button>
						<el-button class="del_btn" type="danger" @click="delClick(scope.row.id)"  v-if="btnAuth('yaopinxinxi','删除')">
							<i class="iconfont icon-shanchu4"></i>
							删除						</el-button>
						<el-button class="cross_btn" v-if="btnAuth('yaopinxinxi','入库')" type="success" @click="rukujiluCrossAddOrUpdateHandler(scope.row,'cross','','','','')">
							<i class="iconfont icon-dingdan3"></i>
							入库
						</el-button>
						<el-button class="cross_btn" v-if="btnAuth('yaopinxinxi','出库')" type="success" @click="chukujiluCrossAddOrUpdateHandler(scope.row,'cross','','','','')">
						<i class="iconfont icon-dingdan3"></i>
						出库
					</el-button>
					<el-button class="cross_btn" v-if="btnAuth('yaopinxinxi','设置阈值')" type="info" @click="setThresholdHandler(scope.row)">
						<i class="iconfont icon-xiugai5"></i>
						设置阈值
					</el-button>
					</template>
				</el-table-column>
			</el-table>
			<el-pagination
				background
				:layout="layouts.join(',')"
				:total="total"
				:page-size="listQuery.limit"
                v-model:current-page="listQuery.page"
				prev-text="上一页"
				next-text="下一页"
				:hide-on-single-page="false"
				:style='{}'
				:page-sizes="[10, 20, 30, 40, 50, 100]"
				@size-change="sizeChange"
				@current-change="currentChange"  />
		</div>
		<formModel ref="formRef" @formModelChange="formModelChange"></formModel>
		<!-- 统计图弹窗 -->
		<el-dialog v-model="echartVisible" title="统计图" width="70%">
            <div  id="kucunEchart1" style="width:100%;height:600px;"></div>
			<template #footer>
				<span class="formModel_btn_box">
					<el-button class="cancel_btn" @click="echartVisible=false">取消</el-button>
				</span>
			</template>
		</el-dialog>
		<rukujiluFormModel ref="rukujiluFormModelRef" @formModelChange="formModelChange"></rukujiluFormModel>
		<chukujiluFormModel ref="chukujiluFormModelRef" @formModelChange="formModelChange"></chukujiluFormModel>
		<!-- 设置阈值对话框 -->
		<el-dialog v-model="thresholdDialogVisible" title="设置最低库存阈值" width="500px">
			<el-form :model="thresholdForm" label-width="120px">
				<el-form-item label="药品名称">
					{{thresholdForm.yaopinmingcheng}}
				</el-form-item>
				<el-form-item label="当前库存">
					{{thresholdForm.kucun}}
				</el-form-item>
				<el-form-item label="最低库存阈值" required>
					<el-input-number v-model="thresholdForm.lowStockThreshold" :min="0" :max="10000" style="width: 100%;" />
				</el-form-item>
			</el-form>
			<template #footer>
				<span class="formModel_btn_box">
					<el-button class="cancel_btn" @click="thresholdDialogVisible=false">取消</el-button>
					<el-button class="confirm_btn" type="primary" @click="saveThresholdHandler">确定</el-button>
				</span>
			</template>
		</el-dialog>
		<!-- 库存预警记录对话框 -->
		<el-dialog v-model="stockAlertDialogVisible" title="库存预警记录" width="80%">
			<el-table :data="stockAlertList" border v-loading="stockAlertLoading">
				<el-table-column prop="yaopinmingcheng" label="药品名称" min-width="150" />
				<el-table-column prop="currentStock" label="当前库存" min-width="120" />
				<el-table-column prop="lowStockThreshold" label="最低阈值" min-width="120" />
				<el-table-column prop="alertLevel" label="预警级别" min-width="120">
					<template #default="scope">
						<el-tag :type="scope.row.alertLevel === 1 ? 'warning' : 'danger'" size="small">
							{{scope.row.alertLevel === 1 ? '轻度预警' : '重度预警'}}
						</el-tag>
					</template>
				</el-table-column>
				<el-table-column prop="status" label="状态" min-width="100">
					<template #default="scope">
						<el-tag :type="scope.row.status === 0 ? 'info' : 'success'" size="small">
							{{scope.row.status === 0 ? '未处理' : '已处理'}}
						</el-tag>
					</template>
				</el-table-column>
				<el-table-column prop="addtime" label="预警时间" min-width="180" />
			</el-table>
			<template #footer>
				<span class="formModel_btn_box">
					<el-button class="cancel_btn" @click="stockAlertDialogVisible=false">关闭</el-button>
				</span>
			</template>
		</el-dialog>
		<!-- 采购建议对话框 -->
		<el-dialog v-model="purchaseSuggestionDialogVisible" title="药品采购建议" width="80%">
			<el-table :data="purchaseSuggestionList" border v-loading="purchaseSuggestionLoading">
				<el-table-column prop="yaopinmingcheng" label="药品名称" min-width="150" />
				<el-table-column prop="suggestedQuantity" label="建议采购数量" min-width="120" />
				<el-table-column prop="urgencyLevel" label="紧急程度" min-width="120">
					<template #default="scope">
						<el-tag :type="scope.row.urgencyLevel === 1 ? 'success' : (scope.row.urgencyLevel === 2 ? 'warning' : 'danger')" size="small">
							{{scope.row.urgencyLevel === 1 ? '正常' : (scope.row.urgencyLevel === 2 ? '紧急' : '非常紧急')}}
						</el-tag>
					</template>
				</el-table-column>
				<el-table-column prop="estimatedUsageDays" label="预计可用天数" min-width="120" />
				<el-table-column prop="lastPurchaseQuantity" label="上次采购量" min-width="120" />
				<el-table-column prop="remark" label="备注" min-width="200" show-overflow-tooltip />
				<el-table-column prop="addtime" label="生成时间" min-width="180" />
			</el-table>
			<template #footer>
				<span class="formModel_btn_box">
					<el-button class="cancel_btn" @click="purchaseSuggestionDialogVisible=false">关闭</el-button>
				</span>
			</template>
		</el-dialog>
	</div>
</template>
<script setup>
	import axios from 'axios'
    import moment from "moment"
	import {
		reactive,
		ref,
		getCurrentInstance,
		nextTick,
		onMounted,
		watch,
		computed,
		inject
	} from 'vue'
	import {
		useRoute,
		useRouter
	} from 'vue-router'
	import {
		ElMessageBox
	} from 'element-plus'
	import {
		useStore
	} from 'vuex';
	const store = useStore()
	const user = computed(()=>store.getters['user/session'])
	const avatar = ref(store.state.user.avatar)
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	import formModel from './formModel.vue'
	//基础信息

	const tableName = 'yaopinxinxi'
	const formName = '药品信息'
	const route = useRoute()
	//基础信息
	onMounted(()=>{
	})
	//列表数据
	const list = ref(null)
	const table = ref(null)
	const listQuery = ref({
		page: 1,
		limit: 10,
		sort: 'id',
		order: 'desc'
	})
	const searchQuery = ref({})
	const selRows = ref([])
	const listLoading = ref(false)
	const listChange = (row) =>{
		nextTick(()=>{
			//table.value.clearSelection()
			table.value.toggleRowSelection(row)
		})
	}
	//列表
	const getList = () => {
		listLoading.value = true
		let params = JSON.parse(JSON.stringify(listQuery.value))
		params['sort'] = 'id'
		params['order'] = 'desc'
		if(searchQuery.value.yaopinmingcheng&&searchQuery.value.yaopinmingcheng!=''){
			params['yaopinmingcheng'] = '%' + searchQuery.value.yaopinmingcheng + '%'
		}
		context.$http({
			url: `${tableName}/page`,
			method: 'get',
			params: params
		}).then(res => {
			listLoading.value = false
			list.value = res.data.data.list
			total.value = Number(res.data.data.total)
		})
	}
	//删
	const delClick = (id) => {
		let ids = ref([])
		if (id) {
			ids.value = [id]
		} else {
			if (selRows.value.length) {
				for (let x in selRows.value) {
					ids.value.push(selRows.value[x].id)
				}
			} else {
				return false
			}
		}
		ElMessageBox.confirm(`是否删除选中${formName}`, '提示', {
			confirmButtonText: '是',
			cancelButtonText: '否',
			type: 'warning',
		}).then(() => {
			context.$http({
				url: `${tableName}/delete`,
				method: 'post',
				data: ids.value
			}).then(res => {
				context?.$toolUtil.message('删除成功', 'success',()=>{
					getList()
				})
			})
		}).catch(_ => {})
	}
	//多选
	const handleSelectionChange = (e) => {
		selRows.value = e
	}
	//列表数据
	//分页
	const total = ref(0)
	const layouts = ref(["total","prev","pager","next","sizes","jumper"])
	const sizeChange = (size) => {
		listQuery.value.limit = size
		getList()
	}
	const currentChange = (page) => {
		listQuery.value.page = page
		getList()
	}
	//分页
	//权限验证
	const btnAuth = (e,a)=>{
		return context?.$toolUtil.isAuth(e,a)
	}
	//搜索
	const searchClick = () => {
		listQuery.value.page = 1
		getList()
	}
	//表单
	const formRef = ref(null)
	const formModelChange=()=>{
		searchClick()
	}
	const addClick = ()=>{
		formRef.value.init()
	}
	const editClick = (id=null)=>{
		if(id){
			formRef.value.init(id,'edit')
			return
		}
		if(selRows.value.length){
			formRef.value.init(selRows.value[0].id,'edit')
		}
	}

	const infoClick = (id=null)=>{
		if(id){
			formRef.value.init(id,'info')
		}
		else if(selRows.value.length){
			formRef.value.init(selRows.value[0].id,'info')
		}
	}
	// 表单
	// 预览文件
	const preClick = (file) =>{
		if(!file){
			context?.$toolUtil.message('文件不存在','error')
		}
		window.open(context?.$config.url + file)
	}
	// 下载文件
	const download = (file) => {
		if(!file){
			context?.$toolUtil.message('文件不存在','error')
		}
		let arr = file.replace(new RegExp('file/', "g"), "")
		axios.get((location.href.split(context?.$config.name).length>1 ? location.href.split(context?.$config.name)[0] :'') + context?.$config.name + '/file/download?fileName=' + arr, {
			headers: {
				token: context?.$toolUtil.storageGet('Token')
			},
			responseType: "blob"
		}).then(({
			data
		}) => {
			const binaryData = [];
			binaryData.push(data);
			const objectUrl = window.URL.createObjectURL(new Blob(binaryData, {
				type: 'application/pdf;chartset=UTF-8'
			}))
			const a = document.createElement('a')
			a.href = objectUrl
			a.download = arr
			// a.click()
			// 下面这个写法兼容火狐
			a.dispatchEvent(new MouseEvent('click', {
				bubbles: true,
				cancelable: true,
				view: window
			}))
			window.URL.revokeObjectURL(data)
		})
	}
    import '@/assets/js/echarts-theme'
	// 统计图1
	const echarts = inject("echarts")
	const echartVisible = ref(false)
	const echartClick1 = ()=>{
		echartVisible.value = true
		nextTick(()=>{
			var kucunEchart1 = echarts.init(document.getElementById("kucunEchart1"),'theme');
			context.$http({
				url: `${tableName}/value/yaopinmingcheng/kucun?order=desc`,
				method: 'get'
			}).then(res=>{
				let obj = res.data.data
				let xAxis = [];
				let yAxis = [];
				let dataList = []
				for(let i=0;i<obj.length;i++){
				    xAxis.push(obj[i].yaopinmingcheng);
				    yAxis.push(parseFloat((obj[i].total)));
                    dataList.push({
				        value: parseFloat((obj[i].total)),
				        name: obj[i].yaopinmingcheng
				    })
				}
				var option = {};
				option = {
    title: {
        text: '药品库存统计',
        left: 'center'
    },
    tooltip: {
        trigger: 'item',
        formatter: '{b} : {c}'
    },
    xAxis: {
        data: xAxis,
        type: 'category',
    },
    yAxis: {
        type: 'value'
    },
    series:{
        data: yAxis,
        type: 'bar',
        barWidth:'20px',
        itemStyle: {
            borderRadius:[4, 4, 4, 4]
        }
      
    }
}
				// 使用刚指定的配置项和数据显示图表。
				kucunEchart1.setOption(option);
				  //根据窗口的大小变动图表
				window.onresize = function() {
				    kucunEchart1.resize();
				};
			})
		})
	}
	import rukujiluFormModel from '@/views/rukujilu/formModel'
	const rukujiluFormModelRef = ref(null)
    const rukujiluCrossAddOrUpdateHandler = (row,type,crossOptAudit,crossOptPay,statusColumnName,tips,statusColumnValue) => {
		if(statusColumnName!=''&&!statusColumnName.startsWith("[")) {
			var obj = row
			for (var o in obj){
				if(o==statusColumnName && obj[o]==statusColumnValue){
					context?.$toolUtil.message(tips,'error')
					return;
				}
			}
		}
		nextTick(()=>{
			rukujiluFormModelRef.value.init(row.id,'cross','入库',row,'yaopinxinxi',statusColumnName,tips,statusColumnValue)
		})
    }
	import chukujiluFormModel from '@/views/chukujilu/formModel'
	const chukujiluFormModelRef = ref(null)
    const chukujiluCrossAddOrUpdateHandler = (row,type,crossOptAudit,crossOptPay,statusColumnName,tips,statusColumnValue) => {
		if(statusColumnName!=''&&!statusColumnName.startsWith("[")) {
			var obj = row
			for (var o in obj){
				if(o==statusColumnName && obj[o]==statusColumnValue){
					context?.$toolUtil.message(tips,'error')
					return;
				}
			}
		}
		nextTick(()=>{
			chukujiluFormModelRef.value.init(row.id,'cross','出库',row,'yaopinxinxi',statusColumnName,tips,statusColumnValue)
		})
    }
	// 设置阈值
	const thresholdDialogVisible = ref(false)
	const thresholdForm = ref({
		id: null,
		yaopinmingcheng: '',
		kucun: 0,
		lowStockThreshold: 0
	})
	const setThresholdHandler = (row) => {
		thresholdForm.value = {
			id: row.id,
			yaopinmingcheng: row.yaopinmingcheng,
			kucun: row.kucun,
			lowStockThreshold: row.lowStockThreshold || 0
		}
		thresholdDialogVisible.value = true
	}
	const saveThresholdHandler = () => {
		if(thresholdForm.value.lowStockThreshold === undefined || thresholdForm.value.lowStockThreshold < 0) {
			context?.$toolUtil.message('请输入有效的最低库存阈值','error')
			return
		}
		context.$http({
			url: `${tableName}/setThreshold`,
			method: 'post',
			data: {
				id: thresholdForm.value.id,
				lowStockThreshold: thresholdForm.value.lowStockThreshold
			}
		}).then(res => {
			context?.$toolUtil.message('设置成功','success')
			thresholdDialogVisible.value = false
			getList()
		})
	}
	// 库存预警检查
	const checkStockAlertHandler = () => {
		context.$http({
			url: `${tableName}/checkStockAlert`,
			method: 'post'
		}).then(res => {
			if(res.data.data && res.data.data.alertCount > 0) {
				context?.$alert(`发现${res.data.data.alertCount}条库存预警，请查看预警记录`)
				// 自动打开预警记录对话框
				getStockAlertList()
			} else {
				context?.$toolUtil.message('库存检查完成，暂无预警','success')
			}
		})
	}
	// 库存预警记录
	const stockAlertDialogVisible = ref(false)
	const stockAlertList = ref([])
	const stockAlertLoading = ref(false)
	const getStockAlertList = () => {
		stockAlertLoading.value = true
		context.$http({
			url: 'stockalert/list',
			method: 'get',
			params: { status: 0 }
		}).then(res => {
			stockAlertLoading.value = false
			stockAlertList.value = res.data.data
			stockAlertDialogVisible.value = true
		})
	}
	// 生成采购建议
	const generatePurchaseSuggestionsHandler = () => {
		context.$http({
			url: `${tableName}/generatePurchaseSuggestions`,
			method: 'post'
		}).then(res => {
			if(res.data.data && res.data.data.suggestionCount > 0) {
				context?.$alert(`已生成${res.data.data.suggestionCount}条采购建议，请查看`)
				// 自动打开采购建议对话框
				getPurchaseSuggestionList()
			} else {
				context?.$toolUtil.message('暂无需要采购的药品','success')
			}
		})
	}
	// 采购建议列表
	const purchaseSuggestionDialogVisible = ref(false)
	const purchaseSuggestionList = ref([])
	const purchaseSuggestionLoading = ref(false)
	const getPurchaseSuggestionList = () => {
		purchaseSuggestionLoading.value = true
		context.$http({
			url: 'purchasesuggestion/list',
			method: 'get'
		}).then(res => {
			purchaseSuggestionLoading.value = false
			purchaseSuggestionList.value = res.data.data
			purchaseSuggestionDialogVisible.value = true
		})
	}
	//初始化
	const init = () => {
		let urlkucun = 'yaopinxinxi/remind/kucun/1'
		urlkucun+=`?remindend=5`
        urlkucun+=`&remindstart=0`
		context.$http({
			url: urlkucun,
			method: 'get'
		}).then(res=>{
			if(res.data.count>0) {
				context?.$alert(`库存有${res.data.count}条记录达到预警`)
			}
		})
		getList()
	}
	init()
</script>
<style lang="scss" scoped>

	// 操作盒子
	.list_search_view {
		// 搜索盒子
		.search_form {
			// 子盒子
			.search_view {
				// 搜索label
				.search_label {
				}
				// 搜索item
				.search_box {
					// 输入框
					:deep(.search_inp) {
					}
				}
			}
			// 搜索按钮盒子
			.search_btn_view {
				// 搜索按钮
				.search_btn {
				}
				// 搜索按钮-悬浮
				.search_btn:hover {
				}
			}
		}
		//头部按钮盒子
		.btn_view {
			// 其他
			:deep(.el-button--default){
			}
			// 其他-悬浮
			:deep(.el-button--default:hover){
			}
			// 新增
			:deep(.el-button--success){
			}
			// 新增-悬浮
			:deep(.el-button--success:hover){
			}
			// 删除
			:deep(.el-button--danger){
			}
			// 删除-悬浮
			:deep(.el-button--danger:hover){
			}
			// 统计
			:deep(.el-button--warning){
			}
			// 统计-悬浮
			:deep(.el-button--warning:hover){
			}
		}
	}
	// 表格样式
	.el-table {
		:deep(.el-table__header-wrapper) {
			thead {
				tr {
					th {
						.cell {
						}
					}
				}
			}
		}
		:deep(.el-table__body-wrapper) {
			tbody {
				tr {
					td {
						.cell {
							// 编辑
							.el-button--primary {
							}
							// 编辑-悬浮
							.el-button--primary:hover {
							}
							// 详情
							.el-button--info {
							}
							// 详情-悬浮
							.el-button--info:hover {
							}
							// 删除
							.el-button--danger {
							}
							// 删除-悬浮
							.el-button--danger:hover {
							}
							// 跨表
							.el-button--success {
							}
							// 跨表-悬浮
							.el-button--success:hover {
							}
							// 操作
							.el-button--warning {
							}
							// 操作-悬浮
							.el-button--warning:hover {
							}
						}
					}
				}
				tr:hover {
					td {
					}
				}
			}
		}
	}
	// 分页器
	.el-pagination {
		// 总页码
		:deep(.el-pagination__total) {
		}
		// 上一页
		:deep(.btn-prev) {
		}
		// 下一页
		:deep(.btn-next) {
		}
		// 上一页禁用
		:deep(.btn-prev:disabled) {
		}
		// 下一页禁用
		:deep(.btn-next:disabled) {
		}
		// 页码
		:deep(.el-pager) {
			// 数字
			.number {
			}
			// 数字悬浮
			.number:hover {
			}
			// 选中
			.number.is-active {
			}
		}
		// sizes
		:deep(.el-pagination__sizes) {
			display: inline-block;
			vertical-align: top;
			font-size: 13px;
			line-height: 28px;
			height: 28px;
			.el-select {
			}
		}
		// 跳页
		:deep(.el-pagination__jump) {
			// 输入框
			.el-input {
			}
		}
	}
</style>
